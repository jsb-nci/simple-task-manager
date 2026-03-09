package com.example.composebasics.ui.home

import androidx.lifecycle.ViewModel
import com.example.composebasics.data.repository.TaskRepository
import com.example.composebasics.data.repository.TaskRepositoryImpl
import com.example.composebasics.domain.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

class HomeViewModel: ViewModel() {

    private val repository: TaskRepository = TaskRepositoryImpl()
    private val _uiState = MutableStateFlow(HomeUIState(task = repository.getTasks()))
    val uiState: StateFlow<HomeUIState> = _uiState

    fun addTask(title: String) {
        val updatedTasks = repository.addTask(title)
        _uiState.value = _uiState.value.copy(task = updatedTasks)
    }

    fun toggleTask(taskId: String) {
        val updatedTasks = repository.toggleTask(taskId)
        _uiState.value = _uiState.value.copy(task = updatedTasks)
    }

    fun deleteTask(taskId: String) {
        val updatedTasks = repository.deleteTask(taskId)
        _uiState.value = _uiState.value.copy(task = updatedTasks)
    }

    fun setFilter(filter: TaskFilter) {
        _uiState.value = _uiState.value.copy(filter = filter)
    }

    fun getVisibleTasks(state: HomeUIState): List<Task> {
        return when (state.filter) {
            TaskFilter.ALL -> state.task
            TaskFilter.ACTIVE -> state.task.filter { !it.isCompleted }
            TaskFilter.COMPLETED -> state.task.filter { it.isCompleted }

        }
    }

}