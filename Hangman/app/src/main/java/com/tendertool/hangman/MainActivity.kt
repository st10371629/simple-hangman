package com.tendertool.hangman

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    private val words = listOf(
        "SPARROW", "EAGLE", "PARROT", "FLAMINGO", "PENGUIN", "PEACOCK", "OWL", "SWAN"
    )
    private lateinit var chosenWord: String
    private lateinit var displayedWord: CharArray
    private var attemptsLeft = 6
    private val wrongGuesses = mutableListOf<Char>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvWord = findViewById<TextView>(R.id.tvWord)
        val etLetter = findViewById<EditText>(R.id.etLetter)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val tvAttempts = findViewById<TextView>(R.id.tvAttempts)
        val tvWrongGuesses = findViewById<TextView>(R.id.tvWrongGuesses)

        // Pick random bird name
        chosenWord = words.random()
        displayedWord = CharArray(chosenWord.length) { '_' }
        tvWord.text = String(displayedWord)

        tvAttempts.text = "Birds left to fly: $attemptsLeft"

        btnGuess.setOnClickListener {
            val input = etLetter.text.toString().uppercase()
            if (input.isEmpty()) return@setOnClickListener
            val letter = input[0]

            if (chosenWord.contains(letter)) {
                for (i in chosenWord.indices) {
                    if (chosenWord[i] == letter) {
                        displayedWord[i] = letter
                    }
                }
                tvWord.text = String(displayedWord)

                if (!displayedWord.contains('_')) {
                    Toast.makeText(this, "You saved the bird! Word was $chosenWord", Toast.LENGTH_LONG).show()
                    btnGuess.isEnabled = false
                }
            } else {
                if (!wrongGuesses.contains(letter)) {
                    attemptsLeft--
                    wrongGuesses.add(letter)
                    tvAttempts.text = "Birds left to fly: $attemptsLeft"
                    tvWrongGuesses.text = "Wrong guesses: ${wrongGuesses.joinToString(", ")}"

                    if (attemptsLeft == 0) {
                        Toast.makeText(this, "The bird flew away! Word was $chosenWord", Toast.LENGTH_LONG).show()
                        btnGuess.isEnabled = false
                    }
                }
            }
            etLetter.text.clear()
        }
    }
}
