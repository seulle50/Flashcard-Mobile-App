package com.example.flashcardsapplication.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val label: String = "", val icon: ImageVector? = null) {
    object Login : Screen("login")
    object Register : Screen("register")
    
    // Bottom Nav Screens
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)
    object CardViewerNav : Screen("card_viewer_nav", "Cards", Icons.Default.LibraryBooks)
    object TestModeNav : Screen("test_mode_nav", "Test", Icons.Default.Quiz)
    object ProgressStats : Screen("progress_stats", "Progress", Icons.Default.BarChart)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)

    // Sub Screens
    object CategoryList : Screen("category_list")
    object CardViewer : Screen("card_viewer/{categoryId}") {
        fun createRoute(categoryId: Int) = "card_viewer/$categoryId"
    }
    object AddCard : Screen("add_card?categoryId={categoryId}&flashcardId={flashcardId}") {
        fun createRoute(categoryId: Int = -1, flashcardId: Int = -1) = 
            "add_card?categoryId=$categoryId&flashcardId=$flashcardId"
    }
    object TestMode : Screen("test_mode/{categoryId}") {
        fun createRoute(categoryId: Int) = "test_mode/$categoryId"
    }
}

val bottomNavItems = listOf(
    Screen.Dashboard,
    Screen.CardViewerNav,
    Screen.TestModeNav,
    Screen.ProgressStats,
    Screen.Settings
)
