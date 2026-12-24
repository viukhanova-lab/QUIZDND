package ru.example.quizdnd

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class DndQuestion(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

class QuizActivity : AppCompatActivity() {

    private lateinit var tvCounter: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var optionButtons: List<Button>

    private val questions = listOf(
        DndQuestion(
            text = "Какой кубик чаще всего бросают для проверки характеристик и атак?",
            options = listOf("d6", "d12", "d20", "d100"),
            correctIndex = 2
        ),
        DndQuestion(
            text = "Какая характеристика отвечает за магию у Волшебника (Wizard)?",
            options = listOf("Мудрость", "Интеллект", "Харизма", "Ловкость"),
            correctIndex = 1
        ),
        DndQuestion(
            text = "Как называется классический монстр с одним большим глазом и множеством глаз на стебельках?",
            options = listOf("Мимик", "Бехолдер", "Лич", "Иллитид"),
            correctIndex = 1
        ),
        DndQuestion(
            text = "Какой класс в D&D 5e получает способность «Ярость» (Rage)?",
            options = listOf("Паладин", "Плут", "Варвар", "Следопыт"),
            correctIndex = 2
        ),
        DndQuestion(
            text = "Какой урон обычно наносит заклинание «Огненный шар» (Fireball) 3-го уровня?",
            options = listOf("6d6", "8d6", "4d8", "10d4"),
            correctIndex = 1
        )
    )

    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvCounter = findViewById(R.id.tvQuestionCounter)
        tvQuestion = findViewById(R.id.tvQuestionText)
        optionButtons = listOf(
            findViewById(R.id.btnOption1),
            findViewById(R.id.btnOption2),
            findViewById(R.id.btnOption3),
            findViewById(R.id.btnOption4)
        )

        showQuestion()

        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index)
            }
        }
    }

    private fun showQuestion() {
        val question = questions[currentIndex]
        tvCounter.text = "Вопрос ${currentIndex + 1} из ${questions.size}"
        tvQuestion.text = question.text

        optionButtons.forEachIndexed { idx, button ->
            button.text = question.options[idx]
            button.isEnabled = true
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        val question = questions[currentIndex]
        if (selectedIndex == question.correctIndex) {
            score++
            Toast.makeText(this, "Критический успех! Верно!", Toast.LENGTH_SHORT).show()
        } else {
            val rightAnswer = question.options[question.correctIndex]
            Toast.makeText(this, "Провал! Правильно: $rightAnswer", Toast.LENGTH_SHORT).show()
        }

        currentIndex++
        if (currentIndex < questions.size) {
            showQuestion()
        } else {
            tvCounter.text = "Квест завершён!"
            tvQuestion.text = "Правильных ответов: $score из ${questions.size}"
            optionButtons.forEach { it.isEnabled = false }
        }
    }
}