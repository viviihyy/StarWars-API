package org.example.model

import kotlinx.serialization.Serializable

@Serializable
data class Starship(
    val name: String,
    val model: String,
    val manufacturer: String,
    val max_atmosphering_speed: String,
    val crew: String,
    val passengers: String
)