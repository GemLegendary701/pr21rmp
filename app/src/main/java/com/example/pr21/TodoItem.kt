package com.example.pr21

data class TodoItem(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val dateCreated: String,
    val isImportant: Boolean = false,
    val category: String = "Общее"
)