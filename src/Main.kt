data class Task (
    val id:Int,
    val title:String,
    var isDone: Boolean = false
)

fun addTask(tasks: MutableList<Task>, nextId: Int): Int {
    print("Nhap ten cong viec: ")
    val title = readln().trim()

    if(title.isBlank()) {
        println("Khong duoc de trong ten cong viec")
        return nextId
    }

    tasks.add(Task(id=nextId, title=title))
    println("Đã thêm công việc $nextId.")
    return nextId+1
}

fun showTasks(tasks: List<Task>) {
    if (tasks.isEmpty()) {
        println("Danh sách trống.")
        return
    }

    for (task in tasks) {
        val status = if (task.isDone) "[x]" else "[ ]"
        println("${task.id}. $status ${task.title}")
    }
}
fun main() {
    val tasks = mutableListOf<Task>()
    var nextId = 1

    while(true) {
        println("1. Add task  2.Display 0.Exit"  )
        when(readln().trim()) {
            "1" -> nextId = addTask(tasks, nextId)
            "2" -> showTasks(tasks)
            "0" -> {
                println("Thoat chuong trinh.")
                break
            }
            else -> println("Lua chon khong hop le.")
        }
    }
}
//ManhDV