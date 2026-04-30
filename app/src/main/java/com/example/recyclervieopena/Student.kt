package com.example.recyclervieopena

import androidx.annotation.DrawableRes

data class Student(

    val id: Int,
    val name: String,
    val ClassName: String,
    val dateOfBirth: String,
    val fatherName: String,
    val position: Int,
    @DrawableRes val ImageResId: Int

)
