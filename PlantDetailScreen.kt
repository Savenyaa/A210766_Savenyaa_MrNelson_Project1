package com.example.a210766_savenyaa_mrnelson_project1

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun PlantDetailScreen(
    viewModel: AppViewModel,
    plantName: String?,
    navController: NavHostController
) {
    val decodedName = plantName?.let { Uri.decode(it) }
    val plant = viewModel.getPlantByName(decodedName)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }

        if (plant == null) {
            Text("Plant not found.")
        } else {
            Icon(
                Icons.Default.LocalFlorist,
                contentDescription = null,
                tint = PrimaryGreen
            )

            Text(
                plant.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Type: ${plant.type}")
                    Text("Sunlight: ${plant.sunlight}")
                    Text("Watering: ${plant.watering}")
                    Text("Difficulty: ${plant.difficulty}")
                    Text("Favorite: ${if (plant.isFavorite) "Yes" else "No"}")
                }
            }

            Button(onClick = { viewModel.toggleFavorite(plant) }) {
                Text(if (plant.isFavorite) "Remove Favorite" else "Add Favorite")
            }
        }
    }
}
