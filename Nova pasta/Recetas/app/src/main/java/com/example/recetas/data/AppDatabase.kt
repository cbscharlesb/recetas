package com.example.recetas.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recetas.Meal

@Database(entities = [Meal::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
    companion object {
        @Volatile private var INST: AppDatabase? = null
        fun get(context: Context): AppDatabase {
            return INST ?: synchronized(this) {
                val db = Room.databaseBuilder(context, AppDatabase::class.java, "recetas.db").build()
                INST = db
                db
            }
        }
    }
}
