package com.example.rayalafoodapp.data

data class Category(
    val id: Int,
    val name: String,
    val imageUrl: String
)

data class Restaurant(
    val id: Int,
    val name: String,
    val imageUrl: String
)

data class Food(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val rating: Double,
    val price: Double
)
