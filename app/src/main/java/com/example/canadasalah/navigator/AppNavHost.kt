package com.example.canadasalah.navigator

import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.canadasalah.presentation.screens.main.MainPrayersScreen
import com.example.canadasalah.presentation.screens.searchscreen.SearchScreen
import com.example.canadasalah.presentation.screens.settingsscreen.SettingsScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        modifier = Modifier.systemBarsPadding(),
        navController = navController,
        startDestination = MainPrayerScreen
    ) {
        composable<MainPrayerScreen> {
            MainPrayersScreen(
                {navController.navigate(MenuSearchScreen)},
                { navController.navigate(MenuSettingsScreen) },

                )
        }
        composable<MenuSearchScreen> {
            SearchScreen(
                onBackClick = {navController.navigateUp()},
                )
        }
        composable<MenuSettingsScreen> {

            SettingsScreen(
                onBackClick = {navController.navigateUp()}
            )
        }


    }
}

