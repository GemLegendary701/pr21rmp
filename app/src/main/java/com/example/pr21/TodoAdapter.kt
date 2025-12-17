package com.example.pr21

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private var todoList: List<TodoItem>,
    private val onCheckChanged: (TodoItem) -> Unit,
    private val onImportantChanged: (TodoItem) -> Unit
) : RecyclerView.Adapter<TodoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textViewTitle: TextView = view.findViewById(R.id.textViewTitle)
        val textViewDescription: TextView = view.findViewById(R.id.textViewDescription)
        val textViewCategory: TextView = view.findViewById(R.id.textViewCategory)
        val textViewDate: TextView = view.findViewById(R.id.textViewDate)
        val checkBoxCompleted: CheckBox = view.findViewById(R.id.checkBoxCompleted)
        val checkBoxImportant: CheckBox = view.findViewById(R.id.checkBoxImportant)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val todo = todoList[position]

        holder.textViewTitle.text = todo.title
        holder.textViewDescription.text = todo.description
        holder.textViewCategory.text = "Категория: ${todo.category}"
        holder.textViewDate.text = "Дата: ${todo.dateCreated}"
        holder.checkBoxCompleted.isChecked = todo.isCompleted
        holder.checkBoxImportant.isChecked = todo.isImportant

        holder.checkBoxCompleted.setOnCheckedChangeListener { _, isChecked ->
            val updatedTodo = todo.copy(isCompleted = isChecked)
            onCheckChanged(updatedTodo)
        }

        holder.checkBoxImportant.setOnCheckedChangeListener { _, isChecked ->
            val updatedTodo = todo.copy(isImportant = isChecked)
            onImportantChanged(updatedTodo)
        }
    }

    override fun getItemCount() = todoList.size

    fun updateList(newList: List<TodoItem>) {
        todoList = newList
        notifyDataSetChanged()
    }
}