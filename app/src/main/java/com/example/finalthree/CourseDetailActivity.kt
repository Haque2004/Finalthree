package com.example.finalthree

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.finalthree.databinding.ActivityCourseDetailBinding

class CourseDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCourseDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCourseDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val course = intent.getSerializableExtra("course") as? Course
        course?.let { displayCourseDetails(it) }

        binding.fabEdit.setOnClickListener {
            val intent = Intent(this, EditCourseActivity::class.java)
            intent.putExtra("course", course)
            startActivity(intent)
            finish()
        }
    }

    private fun displayCourseDetails(course: Course) {
        binding.apply {
            tvCourseName.text = course.name
            tvCourseCode.text = course.code
            tvInstructor.text = "Instructor: ${course.instructor}"
            tvCredits.text = "Credits: ${course.creditHours}"
            tvSchedule.text = "Schedule: ${course.schedule}"
            tvRoom.text = "Room: ${course.room}"
            tvSemester.text = "Semester: ${course.semester}"
        }
    }
}
