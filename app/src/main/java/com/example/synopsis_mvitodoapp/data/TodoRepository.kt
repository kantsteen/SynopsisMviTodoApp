package com.example.synopsis_mvitodoapp.data

class TodoRepository {

    private val todos = mutableListOf<Todo>()
    private var nextId = 1

    fun getTodos(): List<Todo> = todos.toList()

    fun add(text: String): Todo {
        val todo = Todo(nextId++, text)
        todos.add(todo)
        return todo
    }

    fun toggle(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1) {
            val todo = todos[index]
            todos[index] = todo.copy(isCompleted = !todo.isCompleted)
        }
    }

    fun delete(id: Int) {
        todos.removeAll { it.id == id }
    }
}