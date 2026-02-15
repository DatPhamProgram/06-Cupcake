package com.example.cupcake.data

import androidx.compose.ui.graphics.FilterQuality

data class OrderUiState(
    val quantity: Int = 0,
    val flavor: String = "",
    val date : String = "",
    val price: String = "",
    val pickupOptions: List<String> = listOf()
)
