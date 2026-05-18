package com.example.arogyanidhi

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_quiz)

        val income = findViewById<EditText>(R.id.etIncome)
        val family = findViewById<EditText>(R.id.etFamily)

        val radioBpl = findViewById<RadioGroup>(R.id.radioBpl)
        val radioSenior = findViewById<RadioGroup>(R.id.radioSenior)

        val spinner = findViewById<Spinner>(R.id.spOccupation)

        val btnCheck = findViewById<Button>(R.id.btnCheck)

        // Spinner data

        val occupations = arrayOf(
            "Farmer",
            "Labour",
            "Private Employee",
            "Government Employee"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            occupations
        )

        spinner.adapter = adapter

        btnCheck.setOnClickListener {

            val incomeValue = income.text.toString().toInt()

            val familySize = family.text.toString().toInt()

            val bplSelected =
                radioBpl.checkedRadioButtonId == R.id.rbYes

            val seniorSelected =
                radioSenior.checkedRadioButtonId == R.id.rbSeniorYes

            var scheme = ""

            // Decision Tree Logic

            if (incomeValue < 100000 && bplSelected) {

                scheme = "Ayushman Bharat"

            } else if (incomeValue < 250000 && familySize >= 4) {

                scheme = "Aarogyasri Scheme"

            } else if (seniorSelected) {

                scheme = "Senior Citizen Health Scheme"

            } else {

                scheme = "Not Eligible"
            }

            val intent = Intent(this, ResultActivity::class.java)

            intent.putExtra("scheme", scheme)

            startActivity(intent)
        }
    }
}