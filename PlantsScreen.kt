package com.example.a210766_savenyaa_mrnelson_project1

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun PlantsScreen(
    viewModel: AppViewModel,
    navController: NavHostController
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedDifficulty by remember { mutableStateOf("All") }

    val difficulties = listOf("All", "Easy", "Medium", "Hard")

    val filteredPlants = viewModel.plants.filter {
        (selectedDifficulty == "All" || it.difficulty == selectedDifficulty) &&
                (searchQuery.isBlank() || it.name.contains(searchQuery, ignoreCase = true))
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Plant Collection",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search plants") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(difficulties) { level ->
                    FilterChip(
                        selected = selectedDifficulty == level,
                        onClick = { selectedDifficulty = level },
                        label = { Text(level) }
                    )
                }
            }
        }

        items(filteredPlants) { plant ->
            ExpandableCard(plant.name, Icons.Default.LocalFlorist) {
                Text("${plant.type} | ${plant.sunlight}")
                Text("Watering: ${plant.watering}")

                Spacer(Modifier.height(6.dp))

                val difficultyColor = when (plant.difficulty) {
                    "Easy" -> Color(0xFF4CAF50)
                    "Medium" -> Color(0xFFFFA726)
                    else -> Color(0xFFE53935)
                }

                Text(
                    text = plant.difficulty,
                    color = difficultyColor,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            navController.navigate(
                                Routes.plantDetail(Uri.encode(plant.name))
                            )
                        }
                    ) {
                        Text("Details")
                    }

                    IconButton(
                        onClick = { viewModel.toggleFavorite(plant) }
                    ) {
                        Icon(
                            imageVector = if (plant.isFavorite) {
                                Icons.Default.Favorite
                            } else {
                                Icons.Default.FavoriteBorder
                            },
                            contentDescription = null,
                            tint = if (plant.isFavorite) AccentCoral else Color.Gray
                        )
                    }
                }
            }
        }

        if (filteredPlants.isEmpty()) {
            item {
                Text(
                    "No plants found.",
                    color = Color.Gray,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
