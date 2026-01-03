package com.example.studentmanagement

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class UpdateStudentActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var studentId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update_student)

        dbHelper = DatabaseHelper(this)

        // Get student ID from intent (passed from MainActivity)
        studentId = intent.getIntExtra("STUDENT_ID", 0)

        // Find views
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etRegNumber = findViewById<EditText>(R.id.etRegNumber)
        val etCourse = findViewById<EditText>(R.id.etCourse)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        // Load student data
        val student = dbHelper.getStudentById(studentId)
        if (student != null) {
            etFullName.setText(student.fullName)
            etRegNumber.setText(student.regNumber)
            etCourse.setText(student.course)
            etEmail.setText(student.email)
        } else {
            Toast.makeText(this, "Student not found", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnUpdate.setOnClickListener {
            // Get updated values
            val fullName = etFullName.text.toString().trim()
            val regNumber = etRegNumber.text.toString().trim()
            val course = etCourse.text.toString().trim()
            val email = etEmail.text.toString().trim()

            // Validate
            if (fullName.isEmpty() || regNumber.isEmpty() || course.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create updated student object
            val updatedStudent = StudentModel(studentId, fullName, regNumber, course, email)

            // Update in database
            val result = dbHelper.updateStudent(updatedStudent)

            if (result > 0) {
                Toast.makeText(this, "Student updated successfully", Toast.LENGTH_SHORT).show()
                finish() // Close this activity and return to MainActivity
            } else {
                Toast.makeText(this, "Failed to update student", Toast.LENGTH_SHORT).show()
            }
        }
    }
}