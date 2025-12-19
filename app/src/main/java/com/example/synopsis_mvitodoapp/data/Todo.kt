package com.example.synopsis_mvitodoapp.data

data class Todo(
    val id: Int,
    val text: String,
    val isCompleted: Boolean = false
)