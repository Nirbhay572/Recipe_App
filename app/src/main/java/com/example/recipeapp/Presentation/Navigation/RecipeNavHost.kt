package com.example.recipeapp.Presentation.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.recipeapp.Presentation.Screens.HomeScreenUI.HomeScreen
import com.example.recipeapp.Presentation.Screens.RecipeDetailUI.RecipeDetailScreen

@Composable
fun RecipeNavHost(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ){
        composable <HomeRoute>{
            HomeScreen(
                onRecipeClick = { id ->
                    navController.navigate(RecipeDetailRoute(id))}
            )
        }

        composable <RecipeDetailRoute>{backStackEntry ->
            val detailRoute = backStackEntry.toRoute<RecipeDetailRoute>()
            RecipeDetailScreen(recipeId = detailRoute.recipeId, onBack = {navController.popBackStack()})
        }
    }
}