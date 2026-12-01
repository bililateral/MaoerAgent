package com.maoer.agent.data.podcast

// Technical development catalog. Rights/stability evidence: content/podcast-shortlist.json.
// Download remains disabled pending per-source review.
object BuiltInPodcasts {
    val sources: List<PodcastSource> = listOf(
        PodcastSource("apple-1030448996", "博物志", "https://bowuzhi.typlog.io/feed/audio.xml", "https://i.typlog.com/bowuzhi/8265386531_995896.png?x-oss-process=style/sl", "艺术", "https://bowuzhi.typlog.io/episodes/"),
        PodcastSource("apple-1498170617", "自我进化论", "https://www.ximalaya.com/album/21056542.xml", "https://image.xyzcdn.net/FukZeHyG-F0POtf8trVanJ1sSTEQ", "休闲", "https://www.xiaoyuzhoufm.com/podcast/5e5de5cb418a84a0467beb90?utm_source=rss"),
        PodcastSource("apple-1455784513", "凹凸电波", "http://www.ximalaya.com/album/19206382.xml", "https://fdfs.xmcdn.com/group83/M08/14/01/wKg5HV71rrvTnZWxAAJT7OHrgyU819.jpg", "喜剧", "https://www.ximalaya.com/album/19206382"),
        PodcastSource("apple-1596363758", "黑猫侦探社", "https://feeds.heymeowfm.com/heymeow.xml", "https://media-one.wavpub.com/covers/8496af2e-9cc0-49ce-bb1e-6847312d0fcc/7aa5332f9df4677d.jpg", "犯罪纪实", "https://podcasts.apple.com/cn/podcast/id1596363758"),
        PodcastSource("apple-1559695855", "知行小酒馆", "https://www.ximalaya.com/album/46199233.xml", "https://image.xyzcdn.net/Fso6ZPHSi62eZJOLhorcqpx8TEwv.jpg", "商务", "https://www.xiaoyuzhoufm.com/podcast/6013f9f58e2f7ee375cf4216?utm_source=rss"),
        PodcastSource("apple-1671490972", "纵横四海", "https://www.ximalaya.com/album/67531569.xml", "https://fdfs.xmcdn.com/storages/6577-audiofreehighqps/51/A1/GAqhcW4Nvm6IAAVJ9wSObs6r.jpeg", "自我完善", "https://www.ximalaya.com/album/67531569"),
        PodcastSource("apple-1676099257", "搞钱女孩", "https://www.ximalaya.com/album/74797134.xml", "https://fdfs.xmcdn.com/storages/eea3-audiofreehighqps/D0/09/GKwRIJIMPUZhAALkdQPZa3Mp.jpeg", "纪实", "https://www.ximalaya.com/album/74797134"),
        PodcastSource("apple-1183662640", "声东击西", "https://feeds.fireside.fm/shengdongjixi/rss", "https://cdn.fireside.fm/file/fireside-images-2024/podcasts/images/8/8dd8a56f-9636-415a-8c00-f9ca6778e511/cover.jpg?v=4", "社会与文化", "https://etw.fm"),
        PodcastSource("apple-1592646595", "不开玩笑 Jokes Aside", "https://proxy.wavpub.com/jokes-aside.xml", "https://fdfs.xmcdn.com/storages/4f2e-audiofreehighqps/B9/AC/GMCoOSIHMWXTAAHfxQG8UYh8.jpeg", "幽默对谈", "https://www.ximalaya.com/album/54201905"),
        PodcastSource("apple-1603580035", "肥话连篇", "http://www.ximalaya.com/album/56109512.xml", "https://fdfs.xmcdn.com/storages/d122-audiofreehighqps/E1/B0/GMCoOSAFrC9EAAK7YQEKhCgG.jpeg", "即兴表演", "https://www.ximalaya.com/album/56109512"),
        PodcastSource("apple-1615939013", "半拿铁 | 商业沉浮录", "https://proxy.wavpub.com/caffebreve.xml", "https://fdfs.xmcdn.com/storages/ac27-audiofreehighqps/71/C8/GMCoOSIHcO5qAAE-OQHg-X-n.jpeg", "创业", "https://www.ximalaya.com/album/60629838"),
        PodcastSource("apple-520986449", "潘吉Jenny告诉你|学英语聊美国|开言英语 · Podcast", "https://openlanguage.com/ez/podcast/learn-english/pj", "https://p3.openlanguage.com/img/ez-data/media_org_5_settings_9_1521087090_show.jpg~0x0.jpg", "语言学习", ""),
        PodcastSource("apple-1794422481", "资讯早7点", "https://www.ximalaya.com/album/109369793.xml", "https://image.xyzcdn.net/FrWEsSK1-jNw43cn00A94VFbOGcv.jpg", "新闻", "https://www.xiaoyuzhoufm.com/podcast/67891a429407dcd1bfbfcfcb?utm_source=rss"),
        PodcastSource("apple-1726135306", "自习室 STUDY ROOM", "https://www.ximalaya.com/album/80074602.xml", "https://fdfs.xmcdn.com/storages/d490-audiofreehighqps/92/54/GMCoOR4JfVAHAAHYyQKcfTSq.jpeg", "健身", "https://www.ximalaya.com/album/80074602"),
        PodcastSource("apple-1552904790", "商业就是这样", "http://www.ximalaya.com/album/46587439.xml", "https://fdfs.xmcdn.com/storages/2b5c-audiofreehighqps/22/03/GKwRIaIJ7ZTwAAPiRgLE4sXp.jpeg", "投资", "https://www.ximalaya.com/album/46587439"),
        PodcastSource("apple-852289138", "原来是这样 Dscience", "http://rss.lizhi.fm/rss/318375.xml", "https://cdn.lizhi.fm/podcast_cover/2019/12/17/2777324026164844615.jpg", "教育", "https://podcasts.apple.com/cn/podcast/id852289138"),
        PodcastSource("apple-1577896182", "不把天聊si", "http://www.ximalaya.com/album/51103902.xml", "https://fdfs.xmcdn.com/storages/6b1f-audiofreehighqps/FC/05/GKwRIaIMoBxsAAFiRAQRTcbn.jpeg", "情感与人际关系", "https://www.ximalaya.com/album/51103902"),
        PodcastSource("apple-1512932915", "来都来了 | 听了再走", "http://www.ximalaya.com/album/31677988.xml", "https://fdfs.xmcdn.com/storages/5554-audiofreehighqps/7B/3E/GKwRIMAK-rhqAAJe0wMobjc2.jpeg", "爱好", "https://www.ximalaya.com/album/31677988"),
        PodcastSource("apple-1492740686", "科技乱炖", "https://feeds.daopub.com/ld.xml", "https://media-one.wavpub.com/covers/7008bf9f-6510-4c43-b035-078e1bfabfff/fa390d6c7c1ac5c9.png", "科技", "https://dao.fm/"),
        PodcastSource("apple-1731784296", "天真不天真", "https://www.ximalaya.com/album/80499437.xml", "https://image.xyzcdn.net/FtIoLXailG9gR94_iMvUCKgZ8Jlh.jpg", "休闲", "https://www.xiaoyuzhoufm.com/podcast/65cef9e3cace72dff8d98de3?utm_source=rss"),
        PodcastSource("apple-1488080680", "谐星聊天会", "https://feeds.danlirencomedy.com/xxlth.xml", "https://media-one.wavpub.com/covers/be42b6bc-6b73-4e8f-b3b7-e1bacf3c4f3f/a6047b5e4b7a1357.jpg", "喜剧", "https://www.danlirencomedy.cn/"),
        PodcastSource("apple-1685155030", "真相壁炉", "https://www.ximalaya.com/album/75738459.xml", "https://fdfs.xmcdn.com/storages/b3f1-audiofreehighqps/BD/CF/GMCoOSQIIU6UAAhQUQIU4bov.jpeg", "犯罪纪实", "https://www.ximalaya.com/album/75738459"),
        PodcastSource("apple-1581271335", "无人知晓", "https://www.ximalaya.com/album/52156660.xml", "https://image.xyzcdn.net/FrJquLUC5yZR0tQrShVB857O8J8g.jpg", "商务", "https://www.xiaoyuzhoufm.com/podcast/611719d3cb0b82e1df0ad29e?utm_source=rss"),
        PodcastSource("apple-1341481060", "忽左忽右", "https://www.ximalaya.com/album/12817863.xml", "https://fdfs.xmcdn.com/group75/M05/71/96/wKgO015fBY6z1B4iABWRIYRfqkE413.png", "社会与文化", "https://www.ximalaya.com/album/12817863"),
        PodcastSource("apple-1796650777", "English Learning Podcast", "https://www.ximalaya.com/album/124489537.xml", "https://fdfs.xmcdn.com/storages/ccfa-audiofreehighqps/5A/E8/GKwRIRwOEua5AAb4DgStTsH5.jpeg", "语言学习", "https://www.ximalaya.com/album/124489537"),
        PodcastSource("apple-657765158", "大内密谈", "http://rss.lizhi.fm/rss/14275.xml", "https://cdn.lizhi.fm/podcast_cover/2018/12/10/2708425912842789447_3000x3000.jpg", "休闲", "https://podcasts.apple.com/cn/podcast/id657765158"),
        PodcastSource("apple-1224483812", "一言不合", "https://www.ximalaya.com/album/5971303.xml", "https://fdfs.xmcdn.com/group59/M04/93/86/wKgLelzNkPKhsNGvAAE6pl2KWCQ991.jpg", "喜剧", "https://www.ximalaya.com/album/5971303"),
        PodcastSource("apple-1771248028", "不吱声", "https://www.ximalaya.com/album/83788460.xml", "https://image.xyzcdn.net/Fs8HnPRvz9ie_zii7Yt-xDLTVGpS.jpg", "犯罪纪实", "https://www.xiaoyuzhoufm.com/podcast/66c0594c0ed65f2e6940fb6e?utm_source=rss"),
        PodcastSource("apple-1256399960", "故事FM", "https://feeds.storyfm.cn/storyfm.xml", "https://media-one.wavpub.com/covers/1ebcbf5d-9dd2-4b69-b681-b54c22541cf2/977035cf6ab63b6e.png", "社会与文化", "https://storyfm.cn/"),
        PodcastSource("apple-1813149436", "BBC 随身英语", "https://www.ximalaya.com/album/86333581.xml", "https://fdfs.xmcdn.com/storages/7ffd-audiofreehighqps/8A/80/GKwRIJILpxGpAAH7WwN8T3qE.jpeg", "语言学习", "https://www.ximalaya.com/album/86333581"),
    )
}
