package com.example.a210766_savenyaa_mrnelson_project1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.twotone.MenuBook
import androidx.compose.material3.Button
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

@Composable
fun JournalScreen(viewModel: AppViewModel) {
    var input by remember { mutableStateOf("") }
    val entries = viewModel.journalEntries

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                "Care Journal",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )
        }

        item {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Write care note") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Button(
                onClick = {
                    if (input.isNotBlank()) {
                        viewModel.addJournalEntry(input)
                        input = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Entry")
            }
        }

        items(entries) {
            ExpandableCard(it.timestamp, Icons.AutoMirrored.TwoTone.MenuBook) {
                Text(it.note)
            }
        }

        if (entries.isEmpty()) {
            item {
                Text("No journal entries yet.")
            }
        }
    }
}
