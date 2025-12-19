package com.example.synopsis_mvitodoapp

sealed class NavRoutes(val route: String) {
    data object MainScreen : NavRoutes("main_screen")
}