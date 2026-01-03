package com.example.studentmanagement

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        dbHelper = DatabaseHelper(this)

        // Find views
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etRegNumber = findViewById<EditText>(R.id.etRegNumber)
        val etCourse = findViewById<EditText>(R.id.etCourse)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            // Get values from EditTexts
            val fullName = etFullName.text.toString().trim()
            val regNumber = etRegNumber.text.toString().trim()
            val course = etCourse.text.toString().trim()
            val email = etEmail.text.toString().trim()

            // Validate
            if (fullName.isEmpty() || regNumber.isEmpty() || course.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create student object
            val student = StudentModel(fullName, regNumber, course, email)

            // Add to database
            val result = dbHelper.addStudent(student)

            if (result != -1L) {
                Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show()
                finish() // Close this activity and return to MainActivity
            } else {
                Toast.makeText(this, "Failed to add student", Toast.LENGTH_SHORT).show()
            }
        }
    }
}