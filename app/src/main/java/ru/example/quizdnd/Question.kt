package ru.example.quizdnd

data class Question(
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int
)