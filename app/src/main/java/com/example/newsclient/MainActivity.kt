package com.example.newsclient

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.newsclient.components.NewsCard
import com.example.newsclient.viewmodel.NewsViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel: NewsViewModel = viewModel()

            MaterialTheme {

                LazyColumn {

                    items(viewModel.articles) { article ->

                        NewsCard(article)
                    }
                }
            }
        }
    }
}