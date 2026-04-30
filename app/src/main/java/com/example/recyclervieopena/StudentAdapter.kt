package com.example.recyclervieopena

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.RoundedCornersTransformation

class StudentAdapter(private val studentList: List<Student>):
RecyclerView.Adapter<StudentAdapter.StudentViewHolder>(){

    inner class StudentViewHolder(itemView: View):
    RecyclerView.ViewHolder(itemView) {
        val ivProfile: ImageView = itemView.findViewById(R.id.ivStudentProfile)
        val tvName: TextView = itemView.findViewById(R.id.tvStudentName)
        val tvPosition: TextView = itemView.findViewById(R.id.tvPositionBadge)
        val tvClass : TextView = itemView.findViewById(R.id.tvClassName)
        val tvFather: TextView = itemView.findViewById(R.id.tvFatherName)
        val tvDoB: TextView = itemView.findViewById(R.id.tvDOB)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentAdapter.StudentViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.item_student_card, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentAdapter.StudentViewHolder, position: Int) {
        val currentStudent = studentList[position]
        //set simple text data
        holder.tvName.text = currentStudent.name
        holder.tvClass.text = "Class: $(currentStudent.className}"
        holder.tvFather.text = "Father: $(currentStudent.fatherName}"
        holder.tvDoB.text = "BOB: ${currentStudent.dateOfBirth}"
        holder.tvPosition.text = "#${currentStudent.position}"

        //Load the image using coil library

        holder.ivProfile.load(currentStudent.ImageResId) {


            crossfade(true)
            placeholder((android.R.drawable.ic_menu_view))
            error(android.R.drawable.stat_notify_error)
            transformations(RoundedCornersTransformation(16f))
        }
    }

    override fun getItemCount(): Int {
        return studentList.size
    }
}