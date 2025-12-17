package com.example.pr21

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import java.text.SimpleDateFormat
import java.util.*

class AddTodoFragment : Fragment() {

    private lateinit var editTextTitle: EditText
    private lateinit var editTextDescription: EditText
    private lateinit var spinnerCategory: Spinner
    private lateinit var buttonSave: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_add_todo_fragment, container, false)

        editTextTitle = view.findViewById(R.id.editTextTitle)
        editTextDescription = view.findViewById(R.id.editTextDescription)
        spinnerCategory = view.findViewById(R.id.spinnerCategory)
        buttonSave = view.findViewById(R.id.buttonSave)

        setupCategorySpinner()

        buttonSave.setOnClickListener {
            saveTodoItem()
        }

        return view
    }

    private fun setupCategorySpinner() {
        val categories = arrayOf(
            getString(R.string.category_general),
            getString(R.string.category_work),
            getString(R.string.category_study),
            getString(R.string.category_personal)
        )
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = adapter
    }

    private fun saveTodoItem() {
        val title = editTextTitle.text.toString().trim()
        val description = editTextDescription.text.toString().trim()
        val category = spinnerCategory.selectedItem.toString()

        if (title.isEmpty()) {
            Toast.makeText(
                requireContext(),
                getString(R.string.toast_empty_title),
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val prefsHelper = PrefsHelper(requireContext())
        val currentList = prefsHelper.loadTodoList().toMutableList()
        val newId = if (currentList.isEmpty()) 1 else currentList.maxOf { it.id } + 1
        val newTodo = TodoItem(
            id = newId,
            title = title,
            description = description,
            isCompleted = false,
            dateCreated = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date()),
            isImportant = false,
            category = category
        )

        currentList.add(newTodo)
        prefsHelper.saveTodoList(currentList)

        Toast.makeText(
            requireContext(),
            getString(R.string.toast_saved),
            Toast.LENGTH_SHORT
        ).show()

        editTextTitle.text.clear()
        editTextDescription.text.clear()
        spinnerCategory.setSelection(0)
    }
}