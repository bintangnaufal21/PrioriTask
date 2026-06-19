package com.example.prioritask.navigation

sealed class Screen(val route: String) {

    data object Dashboard : Screen("dashboard")

    data object Schedule : Screen("schedule")

    data object Task : Screen("task")
}