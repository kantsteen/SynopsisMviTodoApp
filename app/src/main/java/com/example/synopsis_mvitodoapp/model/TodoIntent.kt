package com.example.synopsis_mvitodoapp.model

sealed class TodoIntent {
    data class AddTodo(val text: String) : TodoIntent()
    data class ToggleTodo(val id: Int) : TodoIntent()
    data class DeleteTodo(val id: Int) : TodoIntent()
}