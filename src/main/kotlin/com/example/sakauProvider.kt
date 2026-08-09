package com.example

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.*

class TwiceflixProvider : MainAPI() {
    override var mainUrl = "https://twiceflix.com"
    override var name = "Twiceflix"
    override val supportedTypes = setOf(TvType.TvSeries, TvType.AsianDrama)
    override var lang = "en"
    override val hasMainPage = true

    override suspend fun getMainPage(page: Int, request: ExtraPage): HomePageResponse {
        val document = app.get(mainUrl).document
        val items = document.select(".poster-item").mapNotNull {
            val title = it.selectFirst(".title")?.text() ?: return@mapNotNull null
            val href = it.selectFirst("a")?.attr("href") ?: return@mapNotNull null
            val poster = it.selectFirst("img")?.attr("src")
            
            newTvSeriesSearchResponse(title, href, TvType.TvSeries) {
                this.posterUrl = poster
            }
        }
        return newHomePageResponse(HomePageList("Latest Uploads", items))
    }

    override suspend fun load(url: String): LoadResponse {
        val document = app.get(url).document
        val title = document.selectFirst("h1")?.text() ?: "Twiceflix Video"
        val poster = document.selectFirst(".poster img")?.attr("src")
        val episodes = document.select(".episode-list a").map {
            Episode(
                data = it.attr("href"),
                name = it.text()
            )
        }

        return newTvSeriesLoadResponse(title, url, TvType.TvSeries, episodes) {
            this.posterUrl = poster
        }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        val document = app.get(data).document
        val iframeUrl = document.selectFirst("iframe")?.attr("src") ?: return false

        loadExtractor(iframeUrl, subtitleCallback, callback)
        return true
    }
}
