package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize database
        dbHelper = DatabaseHelper(this)

        // Find views
        val rvStudents = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvStudents)
        val tvNoStudents = findViewById<TextView>(R.id.tvNoStudents)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        // Setup RecyclerView
        rvStudents.layoutManager = LinearLayoutManager(this)

        // Load students
        loadStudents(rvStudents, tvNoStudents)

        // Setup FAB click
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddStudentActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh when returning to this screen
        val rvStudents = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvStudents)
        val tvNoStudents = findViewById<TextView>(R.id.tvNoStudents)
        loadStudents(rvStudents, tvNoStudents)
    }

    private fun loadStudents(recyclerView: androidx.recyclerview.widget.RecyclerView, emptyView: TextView) {
        val students = dbHelper.getAllStudents()

        if (students.isEmpty()) {
            // Show empty message
            emptyView.visibility = TextView.VISIBLE
            recyclerView.visibility = android.view.View.GONE
        } else {
            // Hide empty message and show RecyclerView
            emptyView.visibility = TextView.GONE
            recyclerView.visibility = android.view.View.VISIBLE

            // Create and set adapter
            val adapter = StudentAdapter(students,
                onUpdateClick = { student ->
                    // Update button clicked - go to UpdateStudentActivity
                    val intent = Intent(this, UpdateStudentActivity::class.java)
                    intent.putExtra("STUDENT_ID", student.id)
                    startActivity(intent)
                },
                onDeleteClick = { student ->
                    // Delete button clicked - show confirmation dialog
                    AlertDialog.Builder(this)
                        .setTitle("Delete Student")
                        .setMessage("Delete ${student.fullName}?")
                        .setPositiveButton("Yes") { _, _ ->
                            val success = dbHelper.deleteStudent(student.id)
                            if (success > 0) {
                                Toast.makeText(this, "Student deleted", Toast.LENGTH_SHORT).show()
                                loadStudents(recyclerView, emptyView) // Refresh list
                            } else {
                                Toast.makeText(this, "Failed to delete", Toast.LENGTH_SHORT).show()
                            }
                        }
                        .setNegativeButton("No", null)
                        .show()
                }
            )
            recyclerView.adapter = adapter
        }
    }
}