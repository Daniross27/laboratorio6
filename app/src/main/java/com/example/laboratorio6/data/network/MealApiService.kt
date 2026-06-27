package com.example.laboratorio6.data.network

import com.example.laboratorio6.data.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    @GET("search.php")
    suspend fun getMeals(@Query("s") query: String = ""): MealResponse
}
