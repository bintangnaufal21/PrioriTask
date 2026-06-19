package com.example.prioritask.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.prioritask.ui.dashboard.DashboardScreen
import com.example.prioritask.ui.schedule.ScheduleScreen
import com.example.prioritask.ui.task.TaskScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route,
        modifier = modifier
    ) {

        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }

        composable(Screen.Schedule.route) {
            ScheduleScreen()
        }

        composable(Screen.Task.route) {
            TaskScreen()
        }
    }
}