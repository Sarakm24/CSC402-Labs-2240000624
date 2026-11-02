
package sa.edu.iau.cshj.studyplanner

data class PlannerUiState(
    val greeting: String = "Hello, Sara!",
    val tasks: List<StudyTask> = emptyList()
) {
    val totalTasks: Int
        get() = tasks.size

    val completedTasks: Int
        get() = tasks.count { it.isDone }
}
