package com.example.a210766_savenyaa_mrnelson_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.twotone.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.twotone.CheckBox
import androidx.compose.material.icons.twotone.Grass
import androidx.compose.material.icons.twotone.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a210766_savenyaa_mrnelson_project1.ui.theme.A210766_Savenyaa_MrNelson_Project1Theme

val PrimaryGreen = Color(0xFF3A7D44)
val SecondaryGreen = Color(0xFF81C784)
val BackgroundLight = Color(0xFFF5F7F5)
val AccentCoral = Color(0xFFFF6F61)

object Routes {
    const val HOME = "home"
    const val ADD_PLANT = "addPlant"
    const val PLANTS = "plants"
    const val JOURNAL = "journal"
    const val TASKS = "tasks"
    const val DETAIL = "plantDetail/{plantName}"

    fun plantDetail(plantName: String): String {
        return "plantDetail/$plantName"
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            A210766_Savenyaa_MrNelson_Project1Theme {
                Surface(color = BackgroundLight) {
                    GreenFingersApp()
                }
            }
        }
    }
}

@Composable
fun GreenFingersApp(appViewModel: AppViewModel = viewModel()) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNav(navController)
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(appViewModel, navController)
            }

            composable(Routes.ADD_PLANT) {
                AddPlantScreen(appViewModel, navController)
            }

            composable(Routes.PLANTS) {
                PlantsScreen(appViewModel, navController)
            }

            composable(Routes.JOURNAL) {
                JournalScreen(appViewModel)
            }

            composable(Routes.TASKS) {
                TasksScreen(appViewModel)
            }

            composable(Routes.DETAIL) { backStackEntry ->
                val plantName = backStackEntry.arguments?.getString("plantName")
                PlantDetailScreen(appViewModel, plantName, navController)
            }
        }
    }
}

@Composable
fun ExpandableCard(
    title: String,
    icon: ImageVector? = null,
    content: @Composable () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    Icon(icon, contentDescription = null, tint = PrimaryGreen)
                    Spacer(Modifier.width(8.dp))
                }

                Text(title, fontWeight = FontWeight.Bold)
            }

            AnimatedVisibility(expanded) {
                Column {
                    Spacer(Modifier.height(8.dp))
                    content()
                }
            }
        }
    }
}

@Composable
fun BottomNav(navController: NavHostController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == Routes.HOME,
            onClick = {
                navController.navigate(Routes.HOME) {
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.TwoTone.Home, contentDescription = null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.ADD_PLANT,
            onClick = {
                navController.navigate(Routes.ADD_PLANT) {
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.Default.Add, contentDescription = null) },
            label = { Text("Add") }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.PLANTS || currentRoute == Routes.DETAIL,
            onClick = {
                navController.navigate(Routes.PLANTS) {
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.TwoTone.Grass, contentDescription = null) },
            label = { Text("Plants") }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.JOURNAL,
            onClick = {
                navController.navigate(Routes.JOURNAL) {
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.AutoMirrored.TwoTone.MenuBook, contentDescription = null) },
            label = { Text("Journal") }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.TASKS,
            onClick = {
                navController.navigate(Routes.TASKS) {
                    launchSingleTop = true
                }
            },
            icon = { Icon(Icons.TwoTone.CheckBox, contentDescription = null) },
            label = { Text("Tasks") }
        )
    }
}
