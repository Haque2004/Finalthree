package com.example.finalthree

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.finalthree.databinding.ActivityEditCourseBinding
import com.google.firebase.database.FirebaseDatabase

class EditCourseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditCourseBinding
    private val database = FirebaseDatabase.getInstance().getReference("students/user1/courses")
    private lateinit var course: Course

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditCourseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        course = intent.getSerializableExtra("course") as Course
        prefillFields()

        binding.btnUpdate.setOnClickListener {
            updateCourse()
        }

        binding.btnDelete.setOnClickListener {
            showDeleteConfirmation()
        }
    }

    private fun prefillFields() {
        binding.apply {
            etCourseName.setText(course.name)
            etCourseCode.setText(course.code)
            etInstructor.setText(course.instructor)
            etSchedule.setText(course.schedule)
            etRoom.setText(course.room)
            
            val creditsArray = resources.getStringArray(R.array.credit_hours_array)
            val creditIndex = creditsArray.indexOf(course.creditHours.toString())
            if (creditIndex != -1) spinnerCredits.setSelection(creditIndex)

            val semesterArray = resources.getStringArray(R.array.semester_array)
            val semesterIndex = semesterArray.indexOf(course.semester)
            if (semesterIndex != -1) spinnerSemester.setSelection(semesterIndex)
        }
    }

    private fun updateCourse() {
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
        val updatedCourse = Course(course.id, name, code, instructor, credits, schedule, room, semester)

        database.child(course.id).setValue(updatedCourse)
            .addOnSuccessListener {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this, "Course updated successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun showDeleteConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Delete Course")
            .setMessage("Are you sure you want to delete this course?")
            .setPositiveButton("Delete") { _, _ ->
                database.child(course.id).removeValue()
                    .addOnSuccessListener {
                        Toast.makeText(this, "Course deleted", Toast.LENGTH_SHORT).show()
                        finish()
                    }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
