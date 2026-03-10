package com.apptolast.menufrontend.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.apptolast.menufrontend.features.dishdetail.presentation.DishDetailScreenRoot
import com.apptolast.menufrontend.features.home.presentation.HomeScreenRoot
import com.apptolast.menufrontend.features.login.presentation.LoginScreenRoot
import com.apptolast.menufrontend.features.menu.presentation.MenuScreenRoot
import com.apptolast.menufrontend.features.profile.presentation.ProfileScreenRoot

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LoginRoute,
    ) {
        composable<LoginRoute> {
            LoginScreenRoot(
                onLoginSuccess = {
                    navController.navigate(HomeRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                },
                onNavigateToRegister = { /* TODO */ },
            )
        }

        composable<HomeRoute> {
            HomeScreenRoot(
                onRestaurantClick = { restaurantId ->
                    navController.navigate(MenuRoute(restaurantId))
                },
                onNavigateToFavorites = {
                    navController.navigate(FavoritesRoute) {
                        launchSingleTop = true
                    }
                },
                onNavigateToProfile = {
                    navController.navigate(ProfileRoute) {
                        launchSingleTop = true
                    }
                },
            )
        }

        composable<FavoritesRoute> {
            HomeScreenRoot(
                onRestaurantClick = { restaurantId ->
                    navController.navigate(MenuRoute(restaurantId))
                },
                onNavigateToFavorites = { },
                onNavigateToProfile = {
                    navController.navigate(ProfileRoute) {
                        launchSingleTop = true
                    }
                },
            )
        }

        composable<ProfileRoute> {
            ProfileScreenRoot(
                onLogout = {
                    navController.navigate(LoginRoute) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToExplore = {
                    navController.navigate(HomeRoute) {
                        launchSingleTop = true
                    }
                },
                onNavigateToFavorites = {
                    navController.navigate(FavoritesRoute) {
                        launchSingleTop = true
                    }
                },
            )
        }

        composable<MenuRoute> { backStackEntry ->
            val route: MenuRoute = backStackEntry.toRoute()
            MenuScreenRoot(
                restaurantId = route.restaurantId,
                onDishClick = { dishId ->
                    navController.navigate(
                        DishDetailRoute(dishId, route.restaurantId),
                    )
                },
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable<DishDetailRoute> { backStackEntry ->
            val route: DishDetailRoute = backStackEntry.toRoute()
            DishDetailScreenRoot(
                dishId = route.dishId,
                restaurantId = route.restaurantId,
                onNavigateBack = { navController.popBackStack() },
            )
        }
    }
}
