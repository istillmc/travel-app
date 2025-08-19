package com.laohei.travel_app.di

import com.laohei.travel_app.presentation.dashboard.DashboardViewModel
import com.laohei.travel_app.presentation.detail.DetailViewModel
import com.laohei.travel_app.presentation.ticket.TicketViewModel
import com.laohei.travel_app.repository.DashboardRepository
import com.laohei.travel_app.repository.DetailRepository
import com.laohei.travel_app.repository.TicketRepository
import com.laohei.travel_app.room.AppDatabase
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single { AppDatabase.getInstance(get()) }
    singleOf(::DashboardRepository)
    singleOf(::DetailRepository)
    singleOf(::TicketRepository)
    viewModelOf(::DashboardViewModel)
    viewModelOf(::DetailViewModel)
    viewModelOf(::TicketViewModel)
}