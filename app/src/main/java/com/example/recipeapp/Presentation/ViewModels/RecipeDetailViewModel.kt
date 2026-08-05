package com.example.recipeapp.Presentation.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.Data.Remote.Dto.RecipeDTO
import com.example.recipeapp.Data.Remote.KtorClient
import com.example.recipeapp.Data.Remote.RecipeAPIService
import com.example.recipeapp.Data.Repository.RecipeRepositoryImpl
import com.example.recipeapp.Domain.Repository.RecipeRepository
import kotlinx.coroutines.launch

class RecipeDetailViewModel : ViewModel() {

    private val repository: RecipeRepository =
        RecipeRepositoryImpl(apiService = RecipeAPIService(KtorClient.client))

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var recipe by mutableStateOf<RecipeDTO?>(null)
        private set

    fun fetchRecipeDetail(id: Int) {

        isLoading = true
        errorMessage = null

        try {

            viewModelScope.launch {
                recipe = repository.getRecipeByID(id)
            }

        } catch (e: Exception) {

            errorMessage = e.message ?: "An Unexpected Error occurred!"

        } finally {

            isLoading = false

        }


    }


}