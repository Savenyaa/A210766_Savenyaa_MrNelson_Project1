package com.example.a210766_savenyaa_mrnelson_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Plant(
    val name: String,
    val type: String,
    val sunlight: String,
    val watering: String,
    val difficulty: String,
    val isFavorite: Boolean = false
)

data class JournalEntry(val note: String, val timestamp: String)

data class Task(val title: String, val done: Boolean = false)

val samplePlants = listOf(
    Plant("Snake Plant", "Succulent", "Low Light", "Every 2 weeks", "Easy"),
    Plant("Fiddle Leaf Fig", "Tree", "Bright Indirect", "Weekly", "Hard"),
    Plant("Pothos", "Vine", "Any Light", "Weekly", "Easy"),
    Plant("Monstera", "Indoor", "Bright Indirect", "Every 7 days", "Easy"),
    Plant("Cactus", "Succulent", "Full Sun", "Every 14 days", "Easy"),
    Plant("Peace Lily", "Indoor", "Low Light", "Every 3 days", "Medium")
)

val sampleTasks = listOf(
    Task("Water the Ferns"),
    Task("Fertilize Monstera"),
    Task("Repot Orchid")
)

class AppViewModel : ViewModel() {
    var userName by mutableStateOf("")
        private set

    var plants by mutableStateOf(samplePlants)
        private set

    var journalEntries by mutableStateOf(listOf<JournalEntry>())
        private set

    var tasks by mutableStateOf(sampleTasks)
        private set

    fun updateUserName(name: String) {
        userName = name
    }

    fun addPlant(
        name: String,
        type: String,
        sunlight: String,
        watering: String,
        difficulty: String
    ) {
        plants = plants + Plant(
            name = name,
            type = type,
            sunlight = sunlight,
            watering = watering,
            difficulty = difficulty
        )
    }

    fun addJournalEntry(note: String) {
        val time = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date())
        journalEntries = listOf(JournalEntry(note, time)) + journalEntries
    }

    fun addTask(title: String) {
        if (title.isNotBlank()) {
            tasks = tasks + Task(title.trim())
        }
    }

    fun toggleFavorite(plant: Plant) {
        plants = plants.map {
            if (it.name == plant.name) it.copy(isFavorite = !it.isFavorite) else it
        }
    }

    fun toggleTask(task: Task) {
        tasks = tasks.map {
            if (it.title == task.title) it.copy(done = !it.done) else it
        }
    }

    fun getPlantByName(name: String?): Plant? {
        return plants.find { it.name == name }
    }
}
