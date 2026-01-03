package com.example.studentmanagement

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private var studentList: List<StudentModel>,
    private val onUpdateClick: (StudentModel) -> Unit,
    private val onDeleteClick: (StudentModel) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFullName: TextView = itemView.findViewById(R.id.tvFullName)
        val tvRegNumber: TextView = itemView.findViewById(R.id.tvRegNumber)
        val tvCourse: TextView = itemView.findViewById(R.id.tvCourse)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)
        val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = studentList[position]

        holder.tvFullName.text = student.fullName
        holder.tvRegNumber.text = student.regNumber
        holder.tvCourse.text = student.course
        holder.tvEmail.text = student.email

        holder.btnUpdate.setOnClickListener {
            onUpdateClick(student)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(student)
        }
    }

    override fun getItemCount(): Int = studentList.size
}