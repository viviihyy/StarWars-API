package org.example.model

import kotlinx.serialization.Serializable

@Serializable
data class Film(
    val title: String,
    val director: String,
    val producer: String,
    val release_date: String
)