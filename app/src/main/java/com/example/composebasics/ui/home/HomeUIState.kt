package com.example.composebasics.ui.home

import com.example.composebasics.domain.model.Task


enum class TaskFilter { ALL, ACTIVE, COMPLETED }
data class HomeUIState(
    val task: List<Task> = emptyList(),
    val filter: TaskFilter = TaskFilter.ALL)








