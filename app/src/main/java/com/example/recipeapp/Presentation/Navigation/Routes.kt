package com.example.recipeapp.Presentation.Navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute{

}
@Serializable
data class RecipeDetailRoute(val recipeId : Int)