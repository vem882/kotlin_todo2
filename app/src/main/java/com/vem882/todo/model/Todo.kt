package com.vem882.todo.model

import com.google.gson.annotations.SerializedName

data class Todo(
    val userId: Int,
    // @SerializedName("userId") val uID: Int,  // Example if you want to rename the field
    val id: Int,
    val title: String,
    val completed: Boolean
)

sealed interface TodoUiState {
    data class Success(val todos: List<Todo>) : TodoUiState
    object Error : TodoUiState
    object Loading : TodoUiState
}

