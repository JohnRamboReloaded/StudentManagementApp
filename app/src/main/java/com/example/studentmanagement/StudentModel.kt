package com.example.studentmanagement

data class StudentModel(
    val id: Int,
    val fullName: String,
    val regNumber: String,
    val course: String,
    val email: String
) {
    constructor(fullName: String, regNumber: String, course: String, email: String)
            : this(0, fullName, regNumber, course, email)
}