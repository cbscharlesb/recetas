package com.example.recetas.repository

import android.content.Context
import com.example.recetas.Meal
import com.example.recetas.api.RetrofitClient
import com.example.recetas.data.AppDatabase
import kotlinx.coroutines.flow.Flow

class RecetasRepository(context: Context) {
    private val api = RetrofitClient.api
    private val dao = AppDatabase.get(context).recipeDao()

    suspend fun obtenerRandom(): Meal? =
        api.recetaRandom().meals?.firstOrNull()

    suspend fun obtenerPorNombre(nombre: String): Meal? =
        api.buscarPorNombre(nombre).meals?.firstOrNull()

    suspend fun obtenerPorId(id: String): Meal? =
        api.buscarPorId(id).meals?.firstOrNull()

    suspend fun guardarFavorito(meal: Meal) {
        val esencial = Meal(
            meal.idMeal,
            meal.strMeal,
            null,
            meal.strMealThumb,
            meal.strCategory,
            meal.strArea
        )
        dao.insertarFavorito(esencial)
    }

    fun favoritos(): Flow<List<Meal>> = dao.obtenerFavoritos()
}
