// In: com/example/crudopp/NavGraph.kt
package com.example.crudopp

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val sharedViewModel: SharedViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screens.MainScreen.route
    ) {
        composable(route = Screens.MainScreen.route) {
            MainScreen(navController = navController)
        }
        composable(route = Screens.AddDataScreen.route) {
            AddDataScreen(navController = navController, sharedViewModel = sharedViewModel)
        }
        composable(route = Screens.GetDataScreen.route) {
            GetDataScreen(navController = navController, sharedViewModel = sharedViewModel)
        }
        composable(route = Screens.ProfileListScreen.route) {
            ProfileListScreen(navController = navController, sharedViewModel = sharedViewModel)
        }
        composable(route = Screens.ManinClothScreen.route) {
            MainClothHome(navController = navController)
        }
    }
}