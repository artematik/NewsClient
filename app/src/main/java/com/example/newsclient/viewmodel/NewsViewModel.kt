package com.example.newsclient.viewmodel

import com.example.newsclient.model.Article
import com.example.newsclient.repository.NewsRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import android.util.Log

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    var articles by mutableStateOf<List<Article>>(emptyList())
        private set

    init {
        loadNews()
    }

    private fun loadNews() {

        viewModelScope.launch {

            try {

                articles = repository.getNews(
                    "768e0dd1ef204369be3cbac737040bde"
                )
                Log.d("NEWS_DEBUG", "ARTICLES SIZE = ${articles.size}")

            } catch (e: Exception) {
                Log.e("NEWS_DEBUG", e.message ?: "Unknown error")
            }
        }
    }
}