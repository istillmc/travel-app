package com.laohei.travel_app.presentation.detail

import com.laohei.travel_app.room.ItemEntity
import com.laohei.travel_app.room.PopularEntity

data class DetailState(
    val itemEntity: ItemEntity? = null,
    val popularEntity: PopularEntity? = null
)
