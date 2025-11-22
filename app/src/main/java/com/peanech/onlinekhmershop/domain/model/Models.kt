package com.peanech.onlinekhmershop.domain.model

data class Category(
    val id: Int,
    val title: String,
    val iconRes: Int? = null, // Using Int for drawable resource ID for now
    val imageUrl: String? = null
)

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val rating: Double,
    val description: String = "",
    val imageUrls: List<String> = emptyList(),
    val imageRes: Int? = null // Using Int for drawable resource ID for now
)
