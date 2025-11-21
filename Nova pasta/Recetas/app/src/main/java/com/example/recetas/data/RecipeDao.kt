package com.example.recetas.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.recetas.Meal
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarFavorito(meal: Meal)

    @Query("SELECT * FROM favoritos ORDER BY strMeal ASC")
    fun obtenerFavoritos(): Flow<List<Meal>>

    @Query("SELECT * FROM favoritos WHERE idMeal = :id LIMIT 1")
    suspend fun obtenerPorId(id: String): Meal?
}
