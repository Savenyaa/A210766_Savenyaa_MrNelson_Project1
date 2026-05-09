package com.example.a210766_savenyaa_mrnelson_project1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun AddPlantScreen(
    viewModel: AppViewModel,
    navController: NavHostController
) {
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var sunlight by remember { mutableStateOf("") }
    var watering by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf("Easy") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Add Plant",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )
        }

        item {
            Text(
                "Record a plant so it can appear in your collection and detail screen."
            )
        }

        item {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Plant name") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            OutlinedTextField(
                value = type,
                onValueChange = { type = it },
                label = { Text("Plant type") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            OutlinedTextField(
                value = sunlight,
                onValueChange = { sunlight = it },
                label = { Text("Sunlight needed") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            OutlinedTextField(
                value = watering,
                onValueChange = { watering = it },
                label = { Text("Watering frequency") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Difficulty", fontWeight = FontWeight.Bold)

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Easy", "Medium", "Hard").forEach { level ->
                        FilterChip(
                            selected = difficulty == level,
                            onClick = { difficulty = level },
                            label = { Text(level) }
                        )
                    }
                }
            }
        }

        item {
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        viewModel.addPlant(
                            name = name,
                            type = if (type.isBlank()) "Unknown" else type,
                            sunlight = if (sunlight.isBlank()) "Not specified" else sunlight,
                            watering = if (watering.isBlank()) "Not specified" else watering,
                            difficulty = difficulty
                        )

                        navController.navigate(Routes.PLANTS)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Plant")
            }
        }
    }
}
