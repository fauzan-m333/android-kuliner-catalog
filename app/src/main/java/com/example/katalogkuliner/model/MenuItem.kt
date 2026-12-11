package com.example.katalogkuliner.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class MenuItem(
    @StringRes val name: Int,
    @StringRes val summary: Int,
    @StringRes val description: Int,
    @DrawableRes val image: Int
)
