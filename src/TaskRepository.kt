interface TaskRepository {
    fun add(title: String): Task
    fun getAll(): List<Task>
}