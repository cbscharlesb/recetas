package com.example.recetas

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

data class MealsResponse(
    @SerializedName("meals") val meals: List<Meal>?
)

@Entity(tableName = "favoritos")
data class Meal(
    @PrimaryKey @SerializedName("idMeal") val idMeal: String,
    @SerializedName("strMeal") val strMeal: String?,
    @SerializedName("strInstructions") val strInstructions: String?,
    @SerializedName("strMealThumb") val strMealThumb: String?,
    @SerializedName("strCategory") val strCategory: String?,
    @SerializedName("strArea") val strArea: String?
)
