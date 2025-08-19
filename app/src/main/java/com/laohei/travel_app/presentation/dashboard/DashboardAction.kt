package com.laohei.travel_app.presentation.dashboard

import com.laohei.travel_app.room.CategoryEntity
import com.laohei.travel_app.room.LocationEntity

sealed interface DashboardAction {
    data class ChangedLocationAction(val location: LocationEntity) : DashboardAction
    data class ChangedCategoryAction(val category: CategoryEntity) : DashboardAction
}