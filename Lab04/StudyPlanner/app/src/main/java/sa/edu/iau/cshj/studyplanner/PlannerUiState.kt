
package sa.edu.iau.cshj.studyplanner

data class PlannerUiState(
    val greeting: String = "Hello, Sara!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0,
    val tasks: List<String> = emptyList()
)
