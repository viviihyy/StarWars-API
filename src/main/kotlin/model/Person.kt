package org.example.model

import kotlinx.serialization.Serializable

@Serializable
data class Person(
    val name: String,
    val birth_year: String,
    val gender: String,
    val height: String,
    val mass: String
)