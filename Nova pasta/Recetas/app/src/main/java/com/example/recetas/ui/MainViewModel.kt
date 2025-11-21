package com.example.recetas.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetas.Meal
import com.example.recetas.repository.RecetasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(app: Application): AndroidViewModel(app) {
    private val repo = RecetasRepository(app)
    private val _receta = MutableStateFlow<Meal?>(null)
    val receta: StateFlow<Meal?> = _receta
    val favoritos = repo.favoritos()
    private val _detalle = MutableStateFlow<Meal?>(null)
    val detalle: StateFlow<Meal?> = _detalle

    init { obtenerRandom() }

    fun obtenerRandom() {
        viewModelScope.launch {
            _receta.value = repo.obtenerRandom()
        }
    }

    fun descartar() { obtenerRandom() }

    fun guardarFavorito() {
        viewModelScope.launch {
            _receta.value?.let { repo.guardarFavorito(it) }
        }
    }

    fun cargarDetallePorId(id: String) {
        viewModelScope.launch {
            _detalle.value = repo.obtenerPorId(id)
        }
    }

    fun cargarDetallePorNombre(nombre: String) {
        viewModelScope.launch {
            _detalle.value = repo.obtenerPorNombre(nombre)
        }
    }
}
