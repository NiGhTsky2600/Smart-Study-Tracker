package com.jayveeP.A.smartstudytracker

import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SavedSessionsActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var deleteSelectedButton: Button
    private lateinit var deleteAllButton: Button

    private lateinit var sessionsList: MutableList<String>
    private lateinit var checkedItems: MutableList<Boolean>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_sessions)

        listView = findViewById(R.id.sessionsListView)
        deleteSelectedButton = findViewById(R.id.deleteSelectedButton)
        deleteAllButton = findViewById(R.id.deleteAllButton)

        val sharedPrefs = getSharedPreferences("StudySessions", Context.MODE_PRIVATE)
        sessionsList = sharedPrefs.getStringSet("sessionList", emptySet())?.toMutableList() ?: mutableListOf()
        checkedItems = MutableList(sessionsList.size) { false }

        adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_list_item_multiple_choice, sessionsList) {}

        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            checkedItems[position] = !checkedItems[position]
        }

        deleteSelectedButton.setOnClickListener {
            val iterator = sessionsList.iterator()
            var i = 0
            while (iterator.hasNext()) {
                iterator.next()
                if (checkedItems[i]) {
                    iterator.remove()
                }
                i++
            }
            saveSessions()
        }

        deleteAllButton.setOnClickListener {
            sessionsList.clear()
            saveSessions()
        }
    }

    private fun saveSessions() {
        val sharedPrefs = getSharedPreferences("StudySessions", Context.MODE_PRIVATE)
        sharedPrefs.edit().putStringSet("sessionList", sessionsList.toSet()).apply()

        // Refresh list
        checkedItems = MutableList(sessionsList.size) { false }
        adapter.notifyDataSetChanged()
        listView.clearChoices()
    }
}
