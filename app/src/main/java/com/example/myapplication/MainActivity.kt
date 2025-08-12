package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.Button
import android.widget.TextView
import com.example.flashcardapp.AddEditFlashcardActivity
import com.example.flashcardapp.Flashcard

class MainActivity : AppCompatActivity() {

    private val flashcards = mutableListOf<Flashcard>()
    private var currentIndex = 0

    private lateinit var questionText: TextView
    private lateinit var answerText: TextView
    private lateinit var showAnswerButton: Button
    private lateinit var nextButton: Button
    private lateinit var prevButton: Button
    private lateinit var addButton: Button
    private lateinit var editButton: Button
    private lateinit var deleteButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // View binding
        questionText = findViewById(R.id.question_text)
        answerText = findViewById(R.id.answer_text)
        showAnswerButton = findViewById(R.id.show_answer_button)
        nextButton = findViewById(R.id.next_button)
        prevButton = findViewById(R.id.prev_button)
        addButton = findViewById(R.id.add_button)
        editButton = findViewById(R.id.edit_button)
        deleteButton = findViewById(R.id.delete_button)

        // Sample flashcards
        flashcards.add(Flashcard("What is the capital of France?", "Paris"))
        flashcards.add(Flashcard("Who wrote Romeo and Juliet?", "William Shakespeare"))
        flashcards.add(Flashcard("What is the largest ocean on Earth?", "Pacific Ocean"))
        flashcards.add(Flashcard("How many continents are there?", "7"))
        flashcards.add(Flashcard("Who discovered gravity?", "Isaac Newton"))
        flashcards.add(Flashcard("What is the currency of Japan?", "Yen"))
        flashcards.add(Flashcard("Which planet is closest to the sun?", "Mercury"))
        flashcards.add(Flashcard("What year did World War II end?", "1945"))
        flashcards.add(Flashcard("Who painted the Mona Lisa?", "Leonardo da Vinci"))
        flashcards.add(Flashcard("What is the smallest country in the world?", "Vatican City"))
        flashcards.add(Flashcard("What is the chemical symbol for water?", "H2O"))
        flashcards.add(Flashcard("How many bones are in the adult human body?", "206"))
        flashcards.add(Flashcard("What gas do plants absorb from the air?", "Carbon Dioxide"))
        flashcards.add(Flashcard("Who developed the theory of relativity?", "Albert Einstein"))
        flashcards.add(Flashcard("What part of the cell contains DNA?", "Nucleus"))
        flashcards.add(Flashcard("What is the boiling point of water in Celsius?", "100"))
        flashcards.add(Flashcard("What organ pumps blood through the body?", "Heart"))
        flashcards.add(Flashcard("What force pulls objects toward the Earth?", "Gravity"))
        flashcards.add(Flashcard("What vitamin do we get from sunlight?", "Vitamin D"))
        flashcards.add(Flashcard("Which planet is known as the Red Planet?", "Mars"))
        flashcards.add(Flashcard("What is 9 × 9?", "81"))
        flashcards.add(Flashcard("What is the square root of 64?", "8"))
        flashcards.add(Flashcard("How many sides does a hexagon have?", "6"))
        flashcards.add(Flashcard("What is 100 divided by 4?", "25"))
        flashcards.add(Flashcard("What is the value of pi (π) up to 2 decimal points?", "3.14"))
        flashcards.add(Flashcard("What is 12% of 50?", "6"))
        flashcards.add(Flashcard("What comes after a million?", "Billion"))
        flashcards.add(Flashcard("What is 0 divided by any number?", "0"))
        flashcards.add(Flashcard("What is 5 cubed (5³)?", "125"))
        flashcards.add(Flashcard("What is a prime number?", "A number divisible only by 1 and itself"))
        flashcards.add(Flashcard("What is the capital of India?", "New Delhi"))
        flashcards.add(Flashcard("Which country has the most people?", "China"))
        flashcards.add(Flashcard("Which desert is the largest in the world?", "Sahara Desert"))
        flashcards.add(Flashcard("What river is the longest in the world?", "Nile"))
        flashcards.add(Flashcard("In which continent is Brazil located?", "South America"))
        flashcards.add(Flashcard("Which country is known as the Land of the Rising Sun?", "Japan"))
        flashcards.add(Flashcard("Which US state is the largest by area?", "Alaska"))
        flashcards.add(Flashcard("What mountain is the highest in the world?", "Mount Everest"))
        flashcards.add(Flashcard("Which country has the city of Istanbul?", "Turkey"))
        flashcards.add(Flashcard("What is the capital of Australia?", "Canberra"))
        flashcards.add(Flashcard("Who was the first President of the USA?", "George Washington"))
        flashcards.add(Flashcard("In which year did India gain independence?", "1947"))
        flashcards.add(Flashcard("Who was Cleopatra?", "Queen of Egypt"))
        flashcards.add(Flashcard("What ancient civilization built the pyramids?", "Egyptians"))
        flashcards.add(Flashcard("Who was the first man on the moon?", "Neil Armstrong"))
        flashcards.add(Flashcard("What wall divided Berlin during the Cold War?", "Berlin Wall"))
        flashcards.add(Flashcard("Who was Napoleon Bonaparte?", "French military leader"))
        flashcards.add(Flashcard("When did the Titanic sink?", "1912"))
        flashcards.add(Flashcard("Who led the Salt March in India?", "Mahatma Gandhi"))
        flashcards.add(Flashcard("What empire was ruled by Julius Caesar?", "Roman Empire"))
        flashcards.add(Flashcard("What does CPU stand for?", "Central Processing Unit"))
        flashcards.add(Flashcard("Who founded Microsoft?", "Bill Gates"))
        flashcards.add(Flashcard("What is the full form of WWW?", "World Wide Web"))
        flashcards.add(Flashcard("What is the parent company of Android?", "Google"))
        flashcards.add(Flashcard("What programming language is used in Android Studio?", "Kotlin or Java"))
        flashcards.add(Flashcard("What does HTML stand for?", "HyperText Markup Language"))
        flashcards.add(Flashcard("What is the use of RAM in a computer?", "Temporary data storage"))
        flashcards.add(Flashcard("Who created Facebook?", "Mark Zuckerberg"))
        flashcards.add(Flashcard("What is a GPU?", "Graphics Processing Unit"))
        flashcards.add(Flashcard("Which company makes the iPhone?", "Apple"))
        flashcards.add(Flashcard("How many players are there in a cricket team?", "11"))
        flashcards.add(Flashcard("Which country has won the most FIFA World Cups?", "Brazil"))
        flashcards.add(Flashcard("What sport uses a shuttlecock?", "Badminton"))
        flashcards.add(Flashcard("What color flag means a car race has ended?", "Checkered flag"))
        flashcards.add(Flashcard("Who is known as the fastest man in the world?", "Usain Bolt"))
        flashcards.add(Flashcard("What sport does Lionel Messi play?", "Football"))
        flashcards.add(Flashcard("In tennis, what is 0 called?", "Love"))
        flashcards.add(Flashcard("What is the national sport of Japan?", "Sumo wrestling"))
        flashcards.add(Flashcard("What is the highest score in a single frame of bowling?", "30"))
        flashcards.add(Flashcard("Which country hosts the Wimbledon tennis tournament?", "United Kingdom"))
        flashcards.add(Flashcard("Which language has the most native speakers?", "Mandarin Chinese"))
        flashcards.add(Flashcard("Which animal is known as the 'King of the Jungle'?", "Lion"))
        flashcards.add(Flashcard("What is the name of Harry Potter's owl?", "Hedwig"))
        flashcards.add(Flashcard("What is the hardest natural substance on Earth?", "Diamond"))
        flashcards.add(Flashcard("What is the national flower of India?", "Lotus"))
        flashcards.add(Flashcard("Which planet has rings around it?", "Saturn"))
        flashcards.add(Flashcard("Which day is celebrated as World Environment Day?", "June 5"))
        flashcards.add(Flashcard("What do bees make?", "Honey"))
        flashcards.add(Flashcard("Which color is a mixture of red and white?", "Pink"))
        flashcards.add(Flashcard("What is the freezing point of water?", "0°C"))
        flashcards.add(Flashcard("How many hours are there in a day?", "24"))
        flashcards.add(Flashcard("What does DNA stand for?", "Deoxyribonucleic Acid"))
        flashcards.add(Flashcard("Which bird is known for its ability to mimic sounds?", "Parrot"))
        flashcards.add(Flashcard("What instrument has 88 keys?", "Piano"))
        flashcards.add(Flashcard("What color is chlorophyll?", "Green"))
        flashcards.add(Flashcard("Who is the Prime Minister of India (2025)?", "Narendra Modi"))
        flashcards.add(Flashcard("What is the tallest animal in the world?", "Giraffe"))
        flashcards.add(Flashcard("What shape is a stop sign?", "Octagon"))
        flashcards.add(Flashcard("Which fruit is yellow and curved?", "Banana"))
        flashcards.add(Flashcard("What is the main ingredient in bread?", "Flour"))
        flashcards.add(Flashcard("What is the largest mammal in the world?", "Blue Whale"))
        flashcards.add(Flashcard("What is the capital city of the USA?", "Washington, D.C."))
        flashcards.add(Flashcard("What gas do humans breathe in?", "Oxygen"))
        flashcards.add(Flashcard("How many legs does a spider have?", "8"))
        flashcards.add(Flashcard("What is the color of the sky on a clear day?", "Blue"))


        showFlashcard()

        showAnswerButton.setOnClickListener {
            answerText.visibility = View.VISIBLE
        }

        nextButton.setOnClickListener {
            if (flashcards.isNotEmpty()) {
                currentIndex = (currentIndex + 1) % flashcards.size
                showFlashcard()
            }
        }

        prevButton.setOnClickListener {
            if (flashcards.isNotEmpty()) {
                currentIndex = if (currentIndex - 1 < 0) flashcards.size - 1 else currentIndex - 1
                showFlashcard()
            }
        }

        addButton.setOnClickListener {
            val intent = Intent(this, AddEditFlashcardActivity::class.java)
            startActivityForResult(intent, REQUEST_ADD)
        }

        editButton.setOnClickListener {
            if (flashcards.isNotEmpty()) {
                val intent = Intent(this, AddEditFlashcardActivity::class.java)
                intent.putExtra("question", flashcards[currentIndex].question)
                intent.putExtra("answer", flashcards[currentIndex].answer)
                intent.putExtra("editIndex", currentIndex)
                startActivityForResult(intent, REQUEST_EDIT)
            }
        }

        deleteButton.setOnClickListener {
            if (flashcards.isNotEmpty()) {
                flashcards.removeAt(currentIndex)
                if (flashcards.isEmpty()) {
                    currentIndex = 0
                } else {
                    currentIndex %= flashcards.size
                }
                showFlashcard()
            }
        }
    }

    private fun showFlashcard() {
        if (flashcards.isEmpty()) {
            questionText.text = "No flashcards available."
            answerText.text = ""
            answerText.visibility = View.GONE
        } else {
            questionText.text = flashcards[currentIndex].question
            answerText.text = flashcards[currentIndex].answer
            answerText.visibility = View.GONE
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && data != null) {
            val question = data.getStringExtra("question") ?: return
            val answer = data.getStringExtra("answer") ?: return
            if (requestCode == REQUEST_ADD) {
                flashcards.add(Flashcard(question, answer))
                currentIndex = flashcards.lastIndex
            } else if (requestCode == REQUEST_EDIT) {
                val index = data.getIntExtra("editIndex", -1)
                if (index in flashcards.indices) {
                    flashcards[index] = Flashcard(question, answer)
                    currentIndex = index
                }
            }
            showFlashcard()
        }
    }

    companion object {
        const val REQUEST_ADD = 1
        const val REQUEST_EDIT = 2
    }
}
