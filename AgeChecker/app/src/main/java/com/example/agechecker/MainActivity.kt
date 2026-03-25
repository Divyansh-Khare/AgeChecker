package com.example.agechecker

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.OvershootInterpolator
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etAge: EditText
    private lateinit var btnCheck: Button
    private lateinit var cardResult: CardView
    private lateinit var tvResultIcon: TextView
    private lateinit var tvResultTitle: TextView
    private lateinit var tvResultMessage: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAge = findViewById(R.id.etAge)
        btnCheck = findViewById(R.id.btnCheck)
        cardResult = findViewById(R.id.cardResult)
        tvResultIcon = findViewById(R.id.tvResultIcon)
        tvResultTitle = findViewById(R.id.tvResultTitle)
        tvResultMessage = findViewById(R.id.tvResultMessage)

        cardResult.visibility = View.GONE

        btnCheck.setOnClickListener {
            checkAge()
        }
    }

    private fun checkAge() {
        val ageText = etAge.text.toString().trim()

        if (ageText.isEmpty()) {
            etAge.error = "Please enter your age"
            etAge.requestFocus()
            return
        }

        val age = ageText.toIntOrNull()

        if (age == null || age <= 0 || age > 150) {
            etAge.error = "Please enter a valid age"
            etAge.requestFocus()
            return
        }

        etAge.error = null

        if (age >= 18) {
            cardResult.setCardBackgroundColor(ContextCompat.getColor(this, R.color.success_green))
            tvResultIcon.text = "✅"
            tvResultTitle.text = "You're 18+"
            tvResultMessage.text = "Welcome! You are $age years old and have full access."
        } else {
            cardResult.setCardBackgroundColor(ContextCompat.getColor(this, R.color.error_red))
            tvResultIcon.text = "🔞"
            tvResultTitle.text = "Under 18"
            tvResultMessage.text = "Sorry! You are $age years old. You must be 18 or older."
        }

        animateResultCard()
    }

    private fun animateResultCard() {
        cardResult.visibility = View.VISIBLE
        cardResult.alpha = 0f
        cardResult.scaleX = 0.7f
        cardResult.scaleY = 0.7f

        val fadeIn = ObjectAnimator.ofFloat(cardResult, "alpha", 0f, 1f)
        val scaleX = ObjectAnimator.ofFloat(cardResult, "scaleX", 0.7f, 1f)
        val scaleY = ObjectAnimator.ofFloat(cardResult, "scaleY", 0.7f, 1f)

        val animSet = AnimatorSet()
        animSet.playTogether(fadeIn, scaleX, scaleY)
        animSet.duration = 400
        animSet.interpolator = OvershootInterpolator(1.2f)
        animSet.start()
    }
}
