package com.example.studentmanagement

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    companion object {
        private const val DATABASE_NAME = "StudentDB"
        private const val DATABASE_VERSION = 1

        const val TABLE_STUDENTS = "students"
        const val COLUMN_ID = "id"
        const val COLUMN_FULL_NAME = "fullName"
        const val COLUMN_REG_NUMBER = "regNumber"
        const val COLUMN_COURSE = "course"
        const val COLUMN_EMAIL = "email"

        private const val CREATE_TABLE_STUDENTS = """
            CREATE TABLE $TABLE_STUDENTS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_FULL_NAME TEXT NOT NULL,
                $COLUMN_REG_NUMBER TEXT NOT NULL UNIQUE,
                $COLUMN_COURSE TEXT NOT NULL,
                $COLUMN_EMAIL TEXT NOT NULL
            )
        """
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_TABLE_STUDENTS)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_STUDENTS")
        onCreate(db)
    }

    fun addStudent(student: StudentModel): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_FULL_NAME, student.fullName)
            put(COLUMN_REG_NUMBER, student.regNumber)
            put(COLUMN_COURSE, student.course)
            put(COLUMN_EMAIL, student.email)
        }

        val id = db.insert(TABLE_STUDENTS, null, values)
        db.close()
        return id
    }

    fun getAllStudents(): List<StudentModel> {
        val studentList = mutableListOf<StudentModel>()
        val selectQuery = "SELECT * FROM $TABLE_STUDENTS ORDER BY $COLUMN_FULL_NAME"
        val db = this.readableDatabase
        val cursor: Cursor? = db.rawQuery(selectQuery, null)

        cursor?.let {
            if (it.moveToFirst()) {
                do {
                    val student = StudentModel(
                        id = it.getInt(it.getColumnIndexOrThrow(COLUMN_ID)),
                        fullName = it.getString(it.getColumnIndexOrThrow(COLUMN_FULL_NAME)),
                        regNumber = it.getString(it.getColumnIndexOrThrow(COLUMN_REG_NUMBER)),
                        course = it.getString(it.getColumnIndexOrThrow(COLUMN_COURSE)),
                        email = it.getString(it.getColumnIndexOrThrow(COLUMN_EMAIL))
                    )
                    studentList.add(student)
                } while (it.moveToNext())
            }
            it.close()
        }

        db.close()
        return studentList
    }

    fun getStudentById(id: Int): StudentModel? {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_STUDENTS,
            arrayOf(COLUMN_ID, COLUMN_FULL_NAME, COLUMN_REG_NUMBER, COLUMN_COURSE, COLUMN_EMAIL),
            "$COLUMN_ID = ?",
            arrayOf(id.toString()),
            null, null, null, null
        )

        return if (cursor.moveToFirst()) {
            val student = StudentModel(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                fullName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FULL_NAME)),
                regNumber = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_REG_NUMBER)),
                course = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COURSE)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL))
            )
            cursor.close()
            db.close()
            student
        } else {
            cursor.close()
            db.close()
            null
        }
    }

    fun updateStudent(student: StudentModel): Int {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_FULL_NAME, student.fullName)
            put(COLUMN_REG_NUMBER, student.regNumber)
            put(COLUMN_COURSE, student.course)
            put(COLUMN_EMAIL, student.email)
        }

        val rowsAffected = db.update(
            TABLE_STUDENTS,
            values,
            "$COLUMN_ID = ?",
            arrayOf(student.id.toString())
        )

        db.close()
        return rowsAffected
    }

    fun deleteStudent(id: Int): Int {
        val db = this.writableDatabase
        val rowsDeleted = db.delete(
            TABLE_STUDENTS,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )

        db.close()
        return rowsDeleted
    }
}