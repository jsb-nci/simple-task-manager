package com.example.composebasics.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(
    viewModelFactory: ViewModelProvider.Factory? = null,
    viewModel: HomeViewModel = viewModel(factory = viewModelFactory)
) {
    val state by viewModel.uiState.collectAsState()
    var title by remember { mutableStateOf("") }
    val visibleTasks = viewModel.getVisibleTasks(state)
    val keyboardController = LocalSoftwareKeyboardController.current
    fun submit() {
        val trimmed = title.trim()
        if (trimmed.isNotEmpty()) {
            viewModel.addTask(trimmed)
            title = ""
            keyboardController?.hide()
        }
    }

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("New task") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(
                        onDone = { submit() })
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = { submit() }) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Add task"
                    )
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .statusBarsPadding()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = state.filter == TaskFilter.ALL,
                    onClick = { viewModel.setFilter(TaskFilter.ALL) },
                    label = { Text("All") },
                    colors = FilterChipDefaults.filterChipColors()
                )
                FilterChip(
                    selected = state.filter == TaskFilter.ACTIVE,
                    onClick = { viewModel.setFilter(TaskFilter.ACTIVE) },
                    label = { Text("Active") },
                    colors = FilterChipDefaults.filterChipColors()
                )
                FilterChip(
                    selected = state.filter == TaskFilter.COMPLETED,
                    onClick = { viewModel.setFilter(TaskFilter.COMPLETED) },
                    label = { Text("Done") },
                    colors = FilterChipDefaults.filterChipColors()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (visibleTasks.isEmpty()) {
                Text(
                    text = when (state.filter) {
                        TaskFilter.ALL -> "No tasks yet. Add your first task"
                        TaskFilter.ACTIVE -> "No active tasks 🎉"
                        TaskFilter.COMPLETED -> "No completed tasks yet."
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    textAlign = TextAlign.Center
                )
            } else {
                LazyColumn {
                    items(visibleTasks, key = { it.id }) { task ->

                        val decoration =
                            if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Text(
                                text = if (task.isCompleted) "✅ ${task.title}" else "⬜ ${task.title}",
                                style = TextStyle(textDecoration = decoration),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.toggleTask(task.id) }
                                    .padding(vertical = 10.dp)
                            )

                            IconButton(onClick = { viewModel.deleteTask(task.id) }) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = "Delete task"
                                )
                            }
                        }
                    }
                }
            }
        }

    }
}





