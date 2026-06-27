package com.example.laboratorio6.ui.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laboratorio6.data.model.Meal
import com.example.laboratorio6.data.network.RetrofitClient
import kotlinx.coroutines.launch

sealed class MealState {
    data object Loading : MealState()
    data class Success(val meals: List<Meal>) : MealState()
    data class Error(val message: String) : MealState()
}

class MealViewModel : ViewModel() {
    private val _state = mutableStateOf<MealState>(MealState.Loading)
    val state: State<MealState> = _state

    init {
        fetchMeals()
    }

    fun fetchMeals(query: String = "") {
        viewModelScope.launch {
            _state.value = MealState.Loading
            try {
                val response = RetrofitClient.apiService.getMeals(query)
                _state.value = MealState.Success(response.meals ?: emptyList())
            } catch (e: Exception) {
                _state.value = MealState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
