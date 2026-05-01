package com.example.finalthree

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.finalthree.databinding.ActivityAddCourseBinding
import com.google.firebase.database.FirebaseDatabase

class AddCourseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCourseBinding
    private val database = FirebaseDatabase.getInstance().getReference("students/user1/courses")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCourseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            saveCourse()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun saveCourse() {
        val name = binding.etCourseName.text.toString().trim()
        val code = binding.etCourseCode.text.toString().trim()
        val instructor = binding.etInstructor.text.toString().trim()
        val credits = binding.spinnerCredits.selectedItem.toString().toInt()
        val schedule = binding.etSchedule.text.toString().trim()
        val room = binding.etRoom.text.toString().trim()
        val semester = binding.spinnerSemester.selectedItem.toString()

        if (name.isEmpty() || code.isEmpty() || instructor.isEmpty()) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = View.VISIBLE
        val courseId = database.push().key ?: return
        val course = Course(courseId, name, code, instructor, credits, schedule, room, semester)

        database.child(courseId).setValue(course)
            .addOnSuccessListener {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this, "Course added successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
