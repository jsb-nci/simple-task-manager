package com.example.composebasics.data.repository

import com.example.composebasics.data.local.TaskDao
import com.example.composebasics.data.local.TaskEntity
import com.example.composebasics.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class RoomTaskRepositoryImpl(private val dao: TaskDao) : TaskRepository {

    override fun getTasks(): Flow<List<Task>> {
        return dao.getAllTasks().map { entities ->
            entities.map { it.toTask() }
        }
    }

    override suspend fun addTask(title: String) {
        val entity = TaskEntity(
            id = UUID.randomUUID().toString(),
            title = title,
            isCompleted = false
        )
        dao.insertTask(entity)
    }

    override suspend fun toggleTask(taskId: String) {
        val entity = dao.getTaskById(taskId) ?: return
        dao.updateTask(entity.copy(isCompleted = !entity.isCompleted))
    }

    override suspend fun deleteTask(taskId: String) {
        dao.deleteTask(taskId)
    }
}

fun TaskEntity.toTask() = Task(id = id, title = title, isCompleted = isCompleted)
fun Task.toEntity() = TaskEntity(id = id, title = title, isCompleted = isCompleted)
