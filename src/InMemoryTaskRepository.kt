class InMemoryTaskRepository : TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    override fun add(title: String): Task {
        val task = Task(id = nextId, title = title)
        tasks.add(task)
        nextId++
        return task
    }

    override fun getAll(): List<Task> {
        return tasks.toList()
    }
}