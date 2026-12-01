"""Application-scoped source binding and DNS, without changing host networking."""
import asyncio
from ipaddress import ip_address
import secrets
import socket
import struct
import time

import httpx


def name_end(data, position):
    while position < len(data):
        length = data[position]
        if length & 0xc0 == 0xc0:
            if position + 2 > len(data):
                break
            return position + 2
        position += 1
        if not length:
            return position
        if length > 63:
            break
        position += length
    raise ValueError('Invalid DNS name')


def resolve_ipv4(host, source, resolver, timeout):
    identifier = secrets.token_bytes(2)
    question = b''.join(bytes([len(label)]) + label.encode('ascii') for label in host.split('.'))
    question += b'\0' + struct.pack('!HH', 1, 1)
    packet = identifier + struct.pack('!HHHHH', 0x0100, 1, 0, 0, 0) + question
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as connection:
        connection.bind((source, 0))
        connection.settimeout(timeout)
        connection.connect((resolver, 53))
        connection.send(packet)
        data = connection.recv(4096)
    if len(data) < 12 or data[:2] != identifier:
        raise ValueError('Invalid DNS response')
    flags, questions, answers = struct.unpack('!HHH', data[2:8])
    if not flags & 0x8000 or flags & 0x020f or questions != 1:
        raise ValueError('DNS lookup failed')
    position = name_end(data, 12) + 4
    addresses, lifetimes = [], []
    for record in range(answers):
        position = name_end(data, position)
        kind, record_class, lifetime, length = struct.unpack('!HHIH', data[position:position + 10])
        position += 10
        end = position + length
        if end > len(data):
            raise ValueError('Incomplete DNS answer')
        if record_class == 1 and kind in (1, 5):
            lifetimes.append(lifetime)
        if kind == 1 and record_class == 1 and length == 4:
            address = socket.inet_ntoa(data[position:end])
            if address not in addresses:
                addresses.append(address)
        position = end
    if not addresses:
        raise ValueError('DNS returned no IPv4 addresses')
    return addresses, min(min(lifetimes), 300)


class DirectNetworkTransport(httpx.AsyncBaseTransport):
    def __init__(self, source, resolver):
        self.source, self.resolver = source, resolver
        self.direct = httpx.AsyncHTTPTransport(local_address=source, trust_env=False)
        self.cache = {}

    async def handle_async_request(self, request):
        host = request.url.raw_host.decode('ascii')
        timeout = dict(request.extensions.get('timeout', {}))
        budget = timeout.get('connect')
        deadline = time.monotonic() + (15 if budget is None else budget)
        try:
            literal = ip_address(host)
        except ValueError:
            literal = None
        if literal is not None:
            if literal.version != 4:
                raise httpx.ConnectError('Direct IPv4 network cannot connect to an IPv6 literal', request=request)
            addresses = [host]
        else:
            addresses, expires = self.cache.get(host, ([], 0))
        if literal is None and (not addresses or time.monotonic() >= expires):
            try:
                addresses, lifetime = await asyncio.to_thread(resolve_ipv4,
                    host, self.source, self.resolver,
                    min(3, max(0.001, deadline - time.monotonic())))
                self.cache[host] = (addresses, time.monotonic() + lifetime)
            except TimeoutError:
                raise httpx.ConnectTimeout('Direct DNS lookup timed out', request=request) from None
            except (OSError, ValueError, IndexError, struct.error):
                raise httpx.ConnectError('Direct DNS lookup failed', request=request) from None
        for index, address in enumerate(addresses):
            remaining = deadline - time.monotonic()
            if remaining <= 0:
                raise httpx.ConnectTimeout('Direct connection timed out', request=request)
            extensions = {**request.extensions,
                'timeout': {**timeout, 'connect': remaining},
                'sni_hostname': host}
            routed = httpx.Request(request.method, request.url.copy_with(host=address),
                headers=request.headers, stream=request.stream, extensions=extensions)
            try:
                return await self.direct.handle_async_request(routed)
            except (httpx.ConnectError, httpx.ConnectTimeout):
                if index == len(addresses) - 1:
                    self.cache.pop(host, None)
                    raise

    async def aclose(self):
        await self.direct.aclose()


def network_transport(settings):
    if settings.network_source_ipv4:
        return DirectNetworkTransport(settings.network_source_ipv4, settings.network_dns_ipv4)
    return None
