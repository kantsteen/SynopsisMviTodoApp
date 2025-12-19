package com.example.synopsis_mvitodoapp.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.synopsis_mvitodoapp.data.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodoViewModel(
    private val repository: TodoRepository = TodoRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(TodoState())
    val state: StateFlow<TodoState> = _state.asStateFlow()

    fun processIntent(intent: TodoIntent) {
        val newState = reduce(intent, _state.value)
        _state.value = newState
    }

    private fun reduce(intent: TodoIntent, currentState: TodoState): TodoState {
        return when (intent) {
            is TodoIntent.AddTodo -> {
                if (intent.text.isNotBlank()) {
                    repository.add(intent.text)
                    currentState.copy(todos = repository.getTodos())
                } else {
                    currentState
                }
            }

            is TodoIntent.ToggleTodo -> {
                repository.toggle(intent.id)
                currentState.copy(todos = repository.getTodos())
            }

            is TodoIntent.DeleteTodo -> {
                repository.delete(intent.id)
                currentState.copy(todos = repository.getTodos())
            }
        }
    }
}