package sa.edu.iau.cshj.studyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme
import sa.edu.iau.cshj.studyplanner.navigation.StudyPlannerApp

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

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkTaskDone: () -> Unit,
    onTaskClick: (String) -> Unit,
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

        Button(
            onClick = onMarkTaskDone,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Mark a Task Done")
        }

        Text(
            text = "Study Task List",
            style = MaterialTheme.typography.titleMedium
        )

        uiState.tasks.forEach { task ->
            OutlinedButton(
                onClick = { onTaskClick(task) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(task)
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit
) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Hello, Sara!",
                totalTasks = 7,
                completedTasks = 0,
                tasks = listOf(
                    "Lab 5 Report",
                    "Study Kotlin",
                    "Prepare for Exam"
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkTaskDone = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        },
        onTaskClick = onTaskClick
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
                greeting = "Hello, Sara!",
                totalTasks = 7,
                completedTasks = 0,
                tasks = listOf(
                    "Lab 5 Report",
                    "Study Kotlin",
                    "Prepare for Exam"
                )
            ),
            onMarkTaskDone = {},
            onTaskClick = {}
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
                greeting = "Hello, Sara!",
                totalTasks = 7,
                completedTasks = 7,
                tasks = listOf(
                    "Lab 5 Report",
                    "Study Kotlin",
                    "Prepare for Exam"
                )
            ),
            onMarkTaskDone = {},
            onTaskClick = {}
        )
    }
}
