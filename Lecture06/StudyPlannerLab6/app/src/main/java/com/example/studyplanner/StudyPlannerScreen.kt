
package com.example.studyplanner

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun StudyPlannerRoute(
    viewModel: StudyPlannerViewModel = viewModel()
) {
    val uiState = viewModel.uiState

    var draft by rememberSaveable {
        mutableStateOf("")
    }

    var reminderEnabled by rememberSaveable {
        mutableStateOf(false)
    }

    StudyPlannerScreen(
        taskCount = uiState.taskCount,
        tasks = uiState.tasks,
        draft = draft,
        onDraftChange = { newText ->
            draft = newText
        },
        onAddTask = {
            if (draft.isNotBlank()) {
                viewModel.addTask(draft)
                draft = ""
            }
        },
        reminderEnabled = reminderEnabled,
        onReminderChange = { enabled ->
            reminderEnabled = enabled
        }
    )
}

@Composable
fun StudyPlannerScreen(
    taskCount: Int,
    tasks: List<String>,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    reminderEnabled: Boolean,
    onReminderChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Study Planner",
            style = MaterialTheme.typography.headlineMedium
        )

        TaskCount(count = taskCount)

        AddTaskRow(
            text = draft,
            onTextChange = onDraftChange,
            onAdd = onAddTask
        )

        tasks.forEach { task ->
            Text(text = "• $task")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Daily study reminder")

            Switch(
                checked = reminderEnabled,
                onCheckedChange = onReminderChange
            )
        }
    }
}
