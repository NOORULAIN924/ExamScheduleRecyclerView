package com.example.recycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExamAdapter(private val examList: List<Exam>) :
    RecyclerView.Adapter<ExamAdapter.ExamViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.exam_card, parent, false)
        return ExamViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExamViewHolder, position: Int) {
        val exam = examList[position]

        holder.tvSubject.text = exam.getSubject()
        holder.tvDate.text = "Date: ${exam.getDate()}"
        holder.tvTime.text = "Time: ${exam.getTime()}"
        holder.tvRoom.text = "Room: ${exam.getRoom()}"
    }

    override fun getItemCount(): Int {
        return examList.size
    }

    class ExamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val tvRoom: TextView = itemView.findViewById(R.id.tvRoom)
    }
}
