package com.example.finalthree

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.recyclerview.widget.RecyclerView
import com.example.finalthree.databinding.ItemCourseBinding

class CourseAdapter(
    private var courseList: MutableList<Course>,
    private val onEditClick: (Course) -> Unit,
    private val onDeleteClick: (Course) -> Unit,
    private val onItemClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>(), Filterable {

    private var courseListFull = ArrayList(courseList)

    inner class CourseViewHolder(val binding: ItemCourseBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courseList[position]
        holder.binding.apply {
            tvCourseName.text = course.name
            tvCourseCode.text = course.code
            tvInstructor.text = "Instructor: ${course.instructor}"
            tvCredits.text = "Credits: ${course.creditHours}"
            tvSchedule.text = course.schedule

            btnEdit.setOnClickListener { onEditClick(course) }
            btnDelete.setOnClickListener { onDeleteClick(course) }
            root.setOnClickListener { onItemClick(course) }
        }
    }

    override fun getItemCount(): Int = courseList.size

    fun updateList(newList: List<Course>) {
        val tempNewList = ArrayList(newList)
        courseList.clear()
        courseList.addAll(tempNewList)
        courseListFull = ArrayList(courseList)
        notifyDataSetChanged()
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val filteredList = mutableListOf<Course>()
                if (constraint.isNullOrEmpty()) {
                    filteredList.addAll(courseListFull)
                } else {
                    val filterPattern = constraint.toString().lowercase().trim()
                    for (item in courseListFull) {
                        if (item.name.lowercase().contains(filterPattern) || 
                            item.code.lowercase().contains(filterPattern)) {
                            filteredList.add(item)
                        }
                    }
                }
                val results = FilterResults()
                results.values = filteredList
                return results
            }

            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                courseList.clear()
                val filteredResults = results?.values as? List<Course>
                if (filteredResults != null) {
                    courseList.addAll(filteredResults)
                }
                notifyDataSetChanged()
            }
        }
    }
}
