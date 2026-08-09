plugins {
    id("com.android.library") version "8.1.1" apply false
    id("org.jetbrains.kotlin.android") version "1.9.10" apply false
    id("com.lagradost.cloudstream3.gradle") version "1.0.0"
}

cloudstream {
    // Name displayed when adding the repo in Cloudstream
    repoName = "Sakau Extension Repo"
    authors = listOf("boestar234-debug")
}
