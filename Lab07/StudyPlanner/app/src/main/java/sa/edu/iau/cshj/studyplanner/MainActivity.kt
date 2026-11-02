
package sa.edu.iau.cshj.studyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.navigation.StudyPlannerApp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyPlannerTheme {
                StudyPlannerApp()
            }
        }
    }
}

private val sampleTasks = listOf(
    StudyTask(1, "Lab 5 Report", "Mobile Applications"),
    StudyTask(2, "Study Kotlin", "Mobile Applications"),
    StudyTask(3, "Prepare for Exam", "Computer Science")
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (String) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "My Study Tasks",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} tasks done"
        )

        LinearProgressIndicator(
            progress = {
                if (uiState.totalTasks > 0) {
                    uiState.completedTasks.toFloat() / uiState.totalTasks
                } else {
                    0f
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Study Task List",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(
                items = uiState.tasks,
                key = { it.id }
            ) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = { id ->
                        val selectedTask = uiState.tasks.firstOrNull {
                            it.id == id
                        }
                        if (selectedTask != null) {
                            onTaskClick(selectedTask.title)
                        }
                    },
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit
) {
    var doneFlags by rememberSaveable {
        mutableStateOf(booleanArrayOf(false, false, false))
    }

    val uiState = PlannerUiState(
        greeting = "Hello, Sara!",
        tasks = sampleTasks.mapIndexed { index, task ->
            task.copy(isDone = doneFlags[index])
        }
    )

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = onTaskClick,
        onDoneChange = { id, checked ->
            val index = sampleTasks.indexOfFirst { it.id == id }

            if (index != -1) {
                doneFlags = doneFlags.copyOf().apply {
                    this[index] = checked
                }
            }
        }
    )
}

@Preview(
    showBackground = true,
    name = "No Tasks Completed"
)
@Composable
private fun PlannerPreviewEmpty() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                tasks = sampleTasks
            ),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}

@Preview(
    showBackground = true,
    name = "Some Tasks Completed"
)
@Composable
private fun PlannerPreviewSome() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                tasks = sampleTasks.mapIndexed { index, task ->
                    task.copy(isDone = index == 0)
                }
            ),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}

@Preview(
    showBackground = true,
    name = "All Tasks Completed"
)
@Composable
private fun PlannerPreviewComplete() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                tasks = sampleTasks.map {
                    it.copy(isDone = true)
                }
            ),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}
