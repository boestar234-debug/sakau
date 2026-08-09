override suspend fun getMainPage(page: Int, request: ExtraPage): HomePageResponse {
    // 1. Send an HTTP GET request to the site using Cloudstream's built-in client
    val document = app.get(mainUrl).document 

    // 2. Select HTML elements using JSoup CSS selectors
    val items = document.select(".poster-item").mapNotNull { element ->
        val title = element.selectFirst(".title")?.text() ?: return@mapNotNull null
        val href = element.selectFirst("a")?.attr("href") ?: return@mapNotNull null
        val poster = element.selectFirst("img")?.attr("src")
        
        // 3. Convert HTML elements into Cloudstream Search Objects
        newTvSeriesSearchResponse(title, href, TvType.TvSeries) {
            this.posterUrl = poster
        }
    }
    
    // 4. Group items under a category header
    return newHomePageResponse(HomePageList("Latest Twiceflix Uploads", items))
}
