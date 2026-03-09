package com.example.composebasics.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composebasics.data.repository.TaskRepository
import com.example.composebasics.domain.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUIState())
    val uiState: StateFlow<HomeUIState> = _uiState

    init {
        viewModelScope.launch {
            repository.getTasks().collect { tasks ->
                _uiState.update { it.copy(task = tasks) }
            }
        }
    }

    fun addTask(title: String) {
        viewModelScope.launch { repository.addTask(title) }
    }

    fun toggleTask(taskId: String) {
        viewModelScope.launch { repository.toggleTask(taskId) }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch { repository.deleteTask(taskId) }
    }

    fun setFilter(filter: TaskFilter) {
        _uiState.update { it.copy(filter = filter) }
    }

    fun getVisibleTasks(state: HomeUIState): List<Task> {
        return when (state.filter) {
            TaskFilter.ALL -> state.task
            TaskFilter.ACTIVE -> state.task.filter { !it.isCompleted }
            TaskFilter.COMPLETED -> state.task.filter { it.isCompleted }
        }
    }
}
