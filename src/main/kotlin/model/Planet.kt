package org.example.model

import kotlinx.serialization.Serializable

@Serializable
data class Planet(
    val name: String,
    val climate: String,
    val terrain: String,
    val population: String,
    val diameter: String
)