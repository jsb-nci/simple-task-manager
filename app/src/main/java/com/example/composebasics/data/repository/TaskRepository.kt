package com.example.composebasics.data.repository

import com.example.composebasics.domain.model.Task

interface TaskRepository {
    fun getTasks(): List<Task>
    fun addTask(title: String): List<Task>
    fun toggleTask(taskId: String): List<Task>
    fun deleteTask(taskId: String): List<Task>
}