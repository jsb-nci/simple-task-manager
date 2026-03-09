package com.example.composebasics.data.repository

import com.example.composebasics.domain.model.Task
import java.util.UUID

class TaskRepositoryImpl {

    private val tasks = mutableListOf<Task>()
    fun getTasks(): List<Task> {
        return tasks.toList()
    }

    fun addTask(title: String): List<Task> {
        val newTask = Task(
            id = UUID.randomUUID().toString(),
            title = title,
            isCompleted = false
        )
        tasks.add(newTask)
        return tasks.toList()
    }

    fun toggleTask(taskId: String): List<Task> {
        val updatedTasks = tasks.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }

        tasks.clear()
        tasks.addAll(updatedTasks)

        return tasks.toList()
    }

    fun deleteTask(taskId: String): List<Task> {
        tasks.removeAll { it.id == taskId }
        return tasks.toList()
    }

}