package com.example.synopsis_mvitodoapp.model

import com.example.synopsis_mvitodoapp.data.Todo

data class TodoState (
    val todos: List<Todo> = emptyList(),
)