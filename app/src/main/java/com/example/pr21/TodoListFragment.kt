package com.example.pr21

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TodoListFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TodoAdapter
    private lateinit var prefsHelper: PrefsHelper

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_todo_list, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewTodos)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        prefsHelper = PrefsHelper(requireContext())

        adapter = TodoAdapter(
            emptyList(),
            onCheckChanged = { updatedTodo ->
                updateTodoInList(updatedTodo)
            },
            onImportantChanged = { updatedTodo ->
                updateTodoInList(updatedTodo)
            }
        )

        recyclerView.adapter = adapter

        return view
    }

    override fun onResume() {
        super.onResume()
        loadTodoList()
    }

    private fun loadTodoList() {
        val todoList = prefsHelper.loadTodoList()
        adapter.updateList(todoList)
    }

    private fun updateTodoInList(updatedTodo: TodoItem) {
        val currentList = prefsHelper.loadTodoList().toMutableList()
        val index = currentList.indexOfFirst { it.id == updatedTodo.id }
        if (index != -1) {
            currentList[index] = updatedTodo
            prefsHelper.saveTodoList(currentList)
            adapter.updateList(currentList)
        }
    }
}