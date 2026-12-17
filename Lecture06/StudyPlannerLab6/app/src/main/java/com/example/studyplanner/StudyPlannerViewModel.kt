
package com.example.studyplanner

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class StudyPlannerUiState(
    val tasks: List<String> = emptyList()
) {
    val taskCount: Int
        get() = tasks.size
}

class StudyPlannerViewModel : ViewModel() {

    var uiState by mutableStateOf(StudyPlannerUiState())
        private set

    fun addTask(title: String) {
        val trimmedTitle = title.trim()

        if (trimmedTitle.isNotBlank()) {
            uiState = uiState.copy(
                tasks = uiState.tasks + trimmedTitle
            )
        }
    }
}
