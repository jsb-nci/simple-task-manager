package com.example.composebasics.data.repository

import com.example.composebasics.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getTasks(): Flow<List<Task>>
    suspend fun addTask(title: String)
    suspend fun toggleTask(taskId: String)
    suspend fun deleteTask(taskId: String)
}
