package com.architecture.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.architecture.feature.home.presentation.home.screen.HomeRoute
import com.architecture.screens.Screens

fun NavGraphBuilder.homeScreen(
) {
    composable<Screens.Home> {
        HomeRoute()
    }
}
