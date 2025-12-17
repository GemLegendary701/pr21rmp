package com.example.pr21

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
class PrefsHelper(context: Context) {
    private val sharedPrefs: SharedPreferences = context.getSharedPreferences("todo_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    companion object {
        private const val KEY_TODO_LIST = "todo_list_json"
        private const val KEY_USER = "user_json"
    }
    fun saveTodoList(todoList: List<TodoItem>) {
        val jsonString = gson.toJson(todoList)
        sharedPrefs.edit().putString(KEY_TODO_LIST, jsonString).apply()
    }
    fun loadTodoList(): List<TodoItem> {
        val jsonString = sharedPrefs.getString(KEY_TODO_LIST, "[]")
        val type = object : TypeToken<List<TodoItem>>() {}.type
        return gson.fromJson(jsonString, type) ?: emptyList()
    }
    fun saveUser(user: User) {
        val jsonString = gson.toJson(user)
        sharedPrefs.edit().putString(KEY_USER, jsonString).apply()
    }
    fun loadUser(): User? {
        val jsonString = sharedPrefs.getString(KEY_USER, null)
        return if (jsonString != null) {
            gson.fromJson(jsonString, User::class.java)
        } else {
            null
        }
    }
    fun isLoggedIn(): Boolean {
        return loadUser() != null
    }
    fun logout() {
        sharedPrefs.edit().remove(KEY_USER).apply()
    }
}