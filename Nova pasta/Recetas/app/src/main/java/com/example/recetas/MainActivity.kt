package com.example.recetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recetas.ui.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val nav = rememberNavController()
            NavHost(navController = nav, startDestination = "explorar") {
                composable("explorar") { Explorador(nav) }
                composable("favoritos") { Favoritos(nav) }
                composable("detalle") { Detalle(nav) }
            }
        }
    }
}

@Composable
fun Explorador(nav: androidx.navigation.NavHostController, vm: MainViewModel = viewModel()) {
    val receta by vm.receta.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = { nav.navigate("favoritos") }) { Text("Favoritos") }
            Button(onClick = { vm.obtenerRandom() }) { Text("Nuevo") }
        }
        Spacer(modifier = Modifier.height(16.dp))
        receta?.let {
            Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(it.strMeal ?: "", style = MaterialTheme.typography.headlineSmall)
                    Spacer(modifier = Modifier.height(8.dp))
                    Image(
                        painter = rememberAsyncImagePainter(it.strMealThumb),
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        Button(onClick = { vm.descartar() }) { Text("Descartar") }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(onClick = { vm.guardarFavorito() }) { Text("Guardar en Favoritos") }
                    }
                }
            }
        } ?: Text("Cargando...")
    }
}

@Composable
fun Favoritos(nav: androidx.navigation.NavHostController, vm: MainViewModel = viewModel()) {
    val lista by vm.favoritos.collectAsState(initial = emptyList())
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { nav.navigate("explorar") }) { Text("Explorar") }
        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(lista) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp).clickable {
                    vm.cargarDetallePorId(item.idMeal)
                    nav.navigate("detalle")
                }) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Image(
                            painter = rememberAsyncImagePainter(item.strMealThumb),
                            contentDescription = null,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(item.strMeal ?: "")
                            Text(item.strCategory ?: "")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Detalle(nav: androidx.navigation.NavHostController, vm: MainViewModel = viewModel()) {
    val d by vm.detalle.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { nav.popBackStack() }) { Text("Volver") }
        Spacer(modifier = Modifier.height(8.dp))
        d?.let {
            Text(it.strMeal ?: "", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Image(
                painter = rememberAsyncImagePainter(it.strMealThumb),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text("Área: ${it.strArea ?: ""}")
            Spacer(Modifier.height(8.dp))
            Text(it.strInstructions ?: "")
        } ?: Text("Cargando detalle...")
    }
}
