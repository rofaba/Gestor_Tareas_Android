package com.example.todo_app

data class Tarea(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val fecha: String,
    val prioridad: Int,
    val completada: Boolean
)
