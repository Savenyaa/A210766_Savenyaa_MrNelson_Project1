package com.example.a210766_savenyaa_mrnelson_project1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.twotone.MenuBook
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(
    viewModel: AppViewModel,
    navController: NavHostController
) {
    val name = viewModel.userName
    val completedTasks = viewModel.tasks.count { it.done }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Welcome",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.Gray
                    )

                    Text(
                        text = if (name.isEmpty()) "GreenFingers" else name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )
                }

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(PrimaryGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (name.isNotEmpty()) name.first().uppercase() else "G",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "SDG 15: Life on Land",
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )

                    Text(
                        text = "Protect biodiversity by learning and caring for native plants. GreenFingers helps users track plants, care tasks, and journal entries to support greener living.",
                        color = Color.DarkGray
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = name,
                onValueChange = { viewModel.updateUserName(it) },
                label = { Text("Enter your name") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    SummaryCard(
                        Icons.Default.LocalFlorist,
                        "${viewModel.plants.size}",
                        "Plants",
                        Modifier.width(140.dp)
                    )
                }

                item {
                    SummaryCard(
                        Icons.AutoMirrored.TwoTone.MenuBook,
                        "${viewModel.journalEntries.size}",
                        "Notes",
                        Modifier.width(140.dp)
                    )
                }

                item {
                    SummaryCard(
                        Icons.Default.CheckCircle,
                        "$completedTasks/${viewModel.tasks.size}",
                        "Tasks Done",
                        Modifier.width(140.dp)
                    )
                }
            }
        }

        item {
            Button(
                onClick = { navController.navigate(Routes.ADD_PLANT) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add New Plant")
            }
        }

        item {
            OutlinedButton(
                onClick = { navController.navigate(Routes.PLANTS) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Plant Collection")
            }
        }

        item {
            Text(
                text = "Featured Plants",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(viewModel.plants.take(5)) { plant ->
                    Card(
                        modifier = Modifier.width(140.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Icon(
                                Icons.Default.LocalFlorist,
                                contentDescription = null,
                                tint = PrimaryGreen
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = plant.name,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = plant.difficulty,
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = PrimaryGreen),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = Color.White
                        )

                        Spacer(Modifier.width(8.dp))

                        Text(
                            text = "Tip of the Day",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Overwatering kills more plants than neglect. Let soil dry first.",
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    icon: ImageVector,
    value: String,
    label: String,
    modifier: Modifier
) {
    Card(modifier = modifier) {
        Column(Modifier.padding(16.dp)) {
            Icon(
                icon,
                contentDescription = null,
                tint = PrimaryGreen
            )

            Text(
                text = value,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
