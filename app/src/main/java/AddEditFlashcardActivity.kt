package com.example.flashcardapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class AddEditFlashcardActivity : AppCompatActivity() {

    private lateinit var questionInput: EditText
    private lateinit var answerInput: EditText
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_flashcard)

        questionInput = findViewById(R.id.edit_question)
        answerInput = findViewById(R.id.edit_answer)
        saveButton = findViewById(R.id.save_button)

        saveButton.setOnClickListener {
            val question = questionInput.text.toString().trim()
            val answer = answerInput.text.toString().trim()

            if (question.isNotEmpty() && answer.isNotEmpty()) {
                val resultIntent = Intent()
                resultIntent.putExtra("question", question)
                resultIntent.putExtra("answer", answer)
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            } else {
                // Optional: Add validation toast
            }
        }
    }
}
