fun addTask (repository: TaskRepository) {
    print("Nhap ten cong viec: ")
    val title = readln().trim()

    if(title.isBlank()) {
        println("Khong de trong ten cong viec.")
        return
    }

    val task = repository.add(title)
    println("Da them cong viec ${task.id}")
}

fun showTasks(tasks: List<Task>) {
    if(tasks.isEmpty()) {
        println("Danh sach rong")
        return
    }
    for(task in tasks) {
        val status = if(task.isDone) "[x]" else "[ ]"
        println("${task.id}. $status ${task.title}")
    }
}

fun main() {
    val repository: TaskRepository = InMemoryTaskRepository()

    while(true) {
        println("1. Add task  2.Display 0.Exit"  )
        when(readln().trim()) {
            "1" -> addTask(repository)
            "2" -> showTasks(repository.getAll())
            "0" -> {
                println("Thoat chuong trinh.")
                break
            }
            else -> println("Lua chon khong hop le.")
        }
    }
}
//ManhDV