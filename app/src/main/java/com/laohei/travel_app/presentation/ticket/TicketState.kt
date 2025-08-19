package com.laohei.travel_app.presentation.ticket

import com.laohei.travel_app.room.ItemEntity
import com.laohei.travel_app.room.PopularEntity

data class TicketState(
    val itemEntity: ItemEntity? = null,
    val popularEntity: PopularEntity? = null
)
