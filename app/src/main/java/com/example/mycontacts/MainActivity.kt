package com.example.mycontacts

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Name of user
        val firstName = "Callum"

        //Surname of user
        val lastName = "Van Stavel"

        //Address of user
        val address = "67 Goffel Street"

        //Gender of user
        val isMale = true

        // Day of Birth
        val dayOfBirth = 19

        //Users month of birth
        val monthOfBirth = "February"

        //Users  year of birth
        val yearOfBirth = 2006

        //Current year for user
        val currentYear = 2026

        //Age in Years
        val age = currentYear - yearOfBirth

        //Years until 100
        val yearsTo100 = 100 - age

        //Age in Months
        val ageMonths = age * 12

        //Age in Days (skipping leap years)
        val ageDays = age * 365

        //Remainder when age is divided by 5
        val remainder = age % 5

        Log.d("MainActivity", "First Name: $firstName")
        Log.d("MainActivity", "Last Name: $lastName")
        Log.d("MainActivity", "Address: $address")
        Log.d("MainActivity", "Is Male: $isMale")
        Log.d("MainActivity", "Day of Birth: $dayOfBirth")
        Log.d("MainActivity", "Month of Birth: $monthOfBirth")
        Log.d("MainActivity", "Year of Birth: $yearOfBirth")
        Log.d("MainActivity", "Current Year: $currentYear")
        Log.d("MainActivity", "Age: $age")
        Log.d("MainActivity", "Years to 100: $yearsTo100")
        Log.d("MainActivity", "Age in Months: $ageMonths")
        Log.d("MainActivity", "Age in Days: $ageDays")
        Log.d("MainActivity", "Remainder: $remainder")
    }
}
