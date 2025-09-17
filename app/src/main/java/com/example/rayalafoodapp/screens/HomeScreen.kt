package com.example.rayalafoodapp.screens

//
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyRow
//import androidx.compose.foundation.lazy.grid.GridCells
//import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
//import androidx.compose.foundation.lazy.grid.items
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import com.example.rayalafoodapp.components.CategoryItem
//import com.example.rayalafoodapp.components.RestaurantItem
//import com.example.rayalafoodapp.components.FoodCard
//import com.example.rayalafoodapp.data.SampleData
//
//@Composable
//fun HomeScreen(userName: String, onLogout: () -> Unit) {
//    Column(modifier = Modifier
//        .fillMaxSize()
//        .padding(16.dp)) {
//
//        // Saludo y Logout
//        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
//            Text(text = "Hola, $userName!", style = MaterialTheme.typography.titleMedium)
//            TextButton(onClick = onLogout) {
//                Text(text = "Cerrar sesión")
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Categorías
//        Text(text = "Categorías", style = MaterialTheme.typography.titleSmall)
//        LazyRow(modifier = Modifier.fillMaxWidth()) {
//            items(SampleData.categories) { category ->
//                CategoryItem(category)
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Restaurantes Populares
//        Text(text = "Restaurantes Populares", style = MaterialTheme.typography.titleSmall)
//        LazyRow(modifier = Modifier.fillMaxWidth()) {
//            items(SampleData.restaurants) { restaurant ->
//                RestaurantItem(restaurant)
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Comidas Recomendadas
//        Text(text = "Comidas Recomendadas", style = MaterialTheme.typography.titleSmall)
//        LazyVerticalGrid(
//            columns = GridCells.Fixed(2),
//            modifier = Modifier.fillMaxHeight(),
//            contentPadding = PaddingValues(4.dp)
//        ) {
//            items(SampleData.foods) { food ->
//                FoodCard(food)
//            }
//        }
//    }
//}
//
