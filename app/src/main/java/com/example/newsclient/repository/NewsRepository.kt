package com.example.newsclient.repository

import com.example.newsclient.model.Article
import com.example.newsclient.api.RetrofitInstance

class NewsRepository {

    suspend fun getNews(apiKey: String): List<Article> {

        return RetrofitInstance.api
            .getTopHeadlines(apiKey = apiKey)
            .articles
    }
}