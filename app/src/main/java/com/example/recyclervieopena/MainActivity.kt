package com.example.recyclervieopena

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var studentAdapter: StudentAdapter
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Initialize the reference variables
        recyclerView = findViewById(R.id.rvStudentList)
        val myStudents = getDummyData()
        studentAdapter = StudentAdapter(myStudents)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = studentAdapter


    }

    private fun getDummyData(): List<Student> {

        return listOf(
            Student(
                id = 1,
                name = "Irfan",
                ClassName = "X-A",
                dateOfBirth = "15/09/2006",
                fatherName = "Ahmad",
                position = 1,
                ImageResId = R.drawable.one
            ),
            Student(
                id = 2,
                name = "Imran",
                ClassName = "X - A",
                dateOfBirth = "15/09/2004",
                fatherName = "Ali",
                position = 2,
                ImageResId = R.drawable.two
            ),

            Student(
                id = 3,
                name = "Shahzeb",
                ClassName = "X - A",
                dateOfBirth = "15/09/2007",
                fatherName = "Hashir",
                position = 3,
                ImageResId = R.drawable.three
            ),

            Student(
                id = 4,
                name = "Irfan",
                ClassName = "X - A",
                dateOfBirth = "15/09/2006",
                fatherName = "Ahmad",
                position = 5,
                ImageResId = R.drawable.four
            ),
            Student(
                id = 5,
                name = "Yasir",
                ClassName = "X - A",
                dateOfBirth = "15/09/2006",
                fatherName = "Anwar",
                position = 4,
                ImageResId = R.drawable.five
            )

            )

    }
}