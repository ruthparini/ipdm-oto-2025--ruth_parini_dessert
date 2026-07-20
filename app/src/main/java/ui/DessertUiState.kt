package com.example.dessertclicker.ui

import androidx.annotation.DrawableRes
import com.example.dessertclicker.R

data class DessertUiState(
    val revenue: Int = 0,
    val dessertsSold: Int = 0,
    @DrawableRes
    val dessertImageId: Int = R.drawable.cupcake,
    val dessertPrice: Int = 5
)