package com.example.recipeapp.Data.Repository

import com.example.recipeapp.Data.Remote.Dto.RecipeDTO
import com.example.recipeapp.Data.Remote.RecipeAPIService
import com.example.recipeapp.Domain.Repository.RecipeRepository

class RecipeRepositoryImpl(private val apiService: RecipeAPIService)  : RecipeRepository{
    override suspend fun getAllRecipes(): List<RecipeDTO> {
        return apiService.getAllRecipes().recipes
    }

    override suspend fun getRecipeByID(id: Int): RecipeDTO {
        return apiService.getRecipeByID(id)
    }
}