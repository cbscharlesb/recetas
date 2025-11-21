package com.example.recetas.api

import com.example.recetas.MealsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("random.php")
    suspend fun recetaRandom(): MealsResponse

    @GET("search.php")
    suspend fun buscarPorNombre(@Query("s") nombre: String): MealsResponse

    @GET("lookup.php")
    suspend fun buscarPorId(@Query("i") id: String): MealsResponse
}
