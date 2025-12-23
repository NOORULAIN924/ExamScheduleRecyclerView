package com.example.recycleview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ExamAdapter
    private lateinit var examList: ArrayList<Exam>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        examList = ArrayList()

        examList.add(Exam("Data Structures", "10 June 2025", "9:00 AM", "Room A1"))
        examList.add(Exam("Database Systems", "12 June 2025", "11:00 AM", "Room B2"))
        examList.add(Exam("Operating Systems", "15 June 2025", "2:00 PM", "Room C3"))
        examList.add(Exam("Software Engineering", "18 June 2025", "9:00 AM", "Room D4"))

        adapter = ExamAdapter(examList)
        recyclerView.adapter = adapter
    }
}
