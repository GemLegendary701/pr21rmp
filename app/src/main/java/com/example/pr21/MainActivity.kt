package com.example.pr21

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    private lateinit var buttonAddTodo: Button
    private lateinit var buttonViewTodos: Button
    private lateinit var buttonLogout: Button
    private lateinit var buttonContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        buttonContainer = findViewById(R.id.buttonContainer)

        val prefsHelper = PrefsHelper(this)
        if (!prefsHelper.isLoggedIn()) {
            buttonContainer.visibility = View.GONE
            showFragment(LoginFragment())
        } else {
            showMainMenu()
        }
    }

    fun showMainMenu() {
        buttonContainer.visibility = View.VISIBLE
        buttonAddTodo = findViewById(R.id.buttonAddTodo)
        buttonViewTodos = findViewById(R.id.buttonViewTodos)
        buttonLogout = findViewById(R.id.buttonLogout)
        showFragment(AddTodoFragment())

        buttonAddTodo.setOnClickListener {
            showFragment(AddTodoFragment())
        }

        buttonViewTodos.setOnClickListener {
            showFragment(TodoListFragment())
        }

        buttonLogout.setOnClickListener {
            val prefsHelper = PrefsHelper(this)
            prefsHelper.logout()
            showFragment(LoginFragment())
            buttonContainer.visibility = View.GONE
        }
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}