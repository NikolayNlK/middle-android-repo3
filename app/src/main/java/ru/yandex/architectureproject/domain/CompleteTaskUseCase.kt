package ru.yandex.architectureproject.domain

import kotlinx.coroutines.delay
import ru.yandex.architectureproject.data.repository.TaskRepository

class CompleteTaskUseCase(
    private val repository: TaskRepository,
) {
    companion object {
        const val DELETE_DELAY_MILLIS = 10 * 1000L
    }

    suspend operator fun invoke(taskId: Int) {
        repository.completeTask(taskId)

        delay(DELETE_DELAY_MILLIS)

        repository.deleteTask(taskId)
    }
}
