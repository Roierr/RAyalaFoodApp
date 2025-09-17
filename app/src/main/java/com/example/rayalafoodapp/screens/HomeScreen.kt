package com.example.rayalafoodapp.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rayalafoodapp.components.CategoryItem
import com.example.rayalafoodapp.components.FoodCard
import com.example.rayalafoodapp.components.RestaurantItem
import com.example.rayalafoodapp.components.TopBar
import com.example.rayalafoodapp.data.SampleData
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.items   // <-- IMPORT CORRECTO
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp


@Composable
fun HomeScreen(
    userName: String,
    onLogout: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp).background(color = Color.White)) {

        TopBar(userName = userName, onLogout = onLogout)
        Spacer(modifier = Modifier.height(16.dp))
        Spacer(modifier = Modifier.height(16.dp))

        // Categorías
        Text(text = "Nuestras categorias", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            ) {
            items(SampleData.categories) { category ->
                CategoryItem(category = category)
            }
        }


        Spacer(modifier = Modifier.height(16.dp))

        //Restaurantes
        Text(text = "Busca los mejores restaurantes\n ", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))
        LazyRow {
            items(SampleData.restaurants) { restaurant ->
                RestaurantItem(restaurant = restaurant)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Nuestras mejores comidas", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 0.dp)
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            items(items = SampleData.foods) { food ->
                FoodCard(food = food)
            }
        }

    }
}


