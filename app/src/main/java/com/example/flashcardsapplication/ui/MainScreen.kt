package com.example.flashcardsapplication.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.flashcardsapplication.navigation.Screen
import com.example.flashcardsapplication.navigation.bottomNavItems
import com.example.flashcardsapplication.ui.addcard.AddCardScreen
import com.example.flashcardsapplication.ui.cardviewer.CardViewerScreen
import com.example.flashcardsapplication.ui.category.CategoryListScreen
import com.example.flashcardsapplication.ui.dashboard.DashboardScreen
import com.example.flashcardsapplication.ui.progress.ProgressStatsScreen
import com.example.flashcardsapplication.ui.settings.SettingsScreen
import com.example.flashcardsapplication.ui.testmode.TestModeScreen
import com.example.flashcardsapplication.viewmodel.FlashcardViewModel

@Composable
fun MainScreen(rootNavController: NavHostController, viewModel: FlashcardViewModel) {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon!!, contentDescription = null) },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(navController)
            }
            composable(Screen.CardViewerNav.route) {
                CategoryListScreen(navController, viewModel)
            }
            composable(Screen.TestModeNav.route) {
                // For "Test Mode" in bottom nav, we can show categories to pick one for testing
                CategoryListScreen(navController, viewModel) 
            }
            composable(Screen.ProgressStats.route) {
                ProgressStatsScreen(navController, viewModel)
            }
            composable(Screen.Settings.route) {
                SettingsScreen(rootNavController)
            }
            
            // Nested sub-screens
            composable(Screen.CategoryList.route) {
                CategoryListScreen(navController, viewModel)
            }
            composable(
                route = Screen.CardViewer.route,
                arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
            ) { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: -1
                CardViewerScreen(navController, viewModel, categoryId)
            }
            composable(
                route = Screen.AddCard.route,
                arguments = listOf(
                    navArgument("categoryId") { type = NavType.IntType; defaultValue = -1 },
                    navArgument("flashcardId") { type = NavType.IntType; defaultValue = -1 }
                )
            ) { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: -1
                val flashcardId = backStackEntry.arguments?.getInt("flashcardId") ?: -1
                AddCardScreen(navController, viewModel, categoryId, flashcardId)
            }
            composable(
                route = Screen.TestMode.route,
                arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
            ) { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: -1
                TestModeScreen(navController, viewModel, categoryId)
            }
        }
    }
}
