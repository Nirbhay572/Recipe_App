package com.example.recipeapp.Domain.Repository

import com.example.recipeapp.Data.Remote.Dto.RecipeDTO

interface RecipeRepository {

    suspend fun getAllRecipes() : List<RecipeDTO>

    suspend fun getRecipeByID(id : Int) : RecipeDTO


}