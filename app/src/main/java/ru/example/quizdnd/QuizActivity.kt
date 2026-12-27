package ru.example.quizdnd

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class QuizActivity : AppCompatActivity() {

    private lateinit var tvCounter: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var optionButtons: List<Button>

    private val questionList = mutableListOf<Question>()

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

        loadQuestionsFromAssets()

        if (questionList.isNotEmpty()) {
            showQuestion()
        } else {
            tvCounter.text = "Ошибка"
            tvQuestion.text = "Вопросы не загружены"
        }

        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index)
            }
        }
    }

    private fun loadQuestionsFromAssets() {
        try {
            val reader = BufferedReader(
                InputStreamReader(
                    assets.open("questions.txt")
                )
            )

            reader.useLines { lines ->
                lines.forEach { line ->
                    val parts = line.split("|")

                    if (parts.size == 6) {
                        val questionText = parts[0].trim()

                        val options = listOf(
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim(),
                            parts[4].trim()
                        )

                        val correctIndex = parts[5].trim().toInt()

                        questionList.add(
                            Question(
                                questionText = questionText,
                                options = options,
                                correctIndex = correctIndex
                            )
                        )
                    }
                }
            }
        } catch (exception: Exception) {
            Toast.makeText(
                this,
                "Не удалось загрузить вопросы",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun showQuestion() {
        val question = questionList[currentIndex]

        tvCounter.text =
            "Вопрос ${currentIndex + 1} из ${questionList.size}"

        tvQuestion.text = question.questionText

        optionButtons.forEachIndexed { index, button ->
            button.text = question.options[index]
            button.isEnabled = true
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        val question = questionList[currentIndex]

        if (selectedIndex == question.correctIndex) {
            score++

            Toast.makeText(
                this,
                "Критический успех! Верно!",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            val rightAnswer = question.options[question.correctIndex]

            Toast.makeText(
                this,
                "Провал! Правильно: $rightAnswer",
                Toast.LENGTH_SHORT
            ).show()
        }

        currentIndex++

        if (currentIndex < questionList.size) {
            showQuestion()
        } else {
            val intent = Intent(this, ResultActivity::class.java)

            intent.putExtra("score", score)
            intent.putExtra("totalQuestions", questionList.size)

            startActivity(intent)
            finish()
        }
    }
}