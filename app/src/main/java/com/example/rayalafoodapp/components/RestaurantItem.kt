package com.example.rayalafoodapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import com.example.rayalafoodapp.data.Restaurant

@Composable
fun RestaurantItem(restaurant: Restaurant, onClick: () -> Unit = {}) {
    Column (
        modifier = Modifier
            .width(130.dp) // mismo ancho que CategoryItem
            .padding(4.dp)
            .clickable{ onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(

        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .background(color = Color.White)
                ,

                contentAlignment = Alignment.Center
            ) {
                val painter = rememberAsyncImagePainter(restaurant.imageUrl)
                Image(
                    painter = painter,
                    contentDescription = restaurant.name,
                    modifier = Modifier.size(90.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = restaurant.name,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
