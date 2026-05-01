package com.jayveeP.A.smartstudytracker

import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class SavedSessionsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_sessions)

        val listView: ListView = findViewById(R.id.sessionsListView)

        val sharedPrefs = getSharedPreferences("StudySessions", Context.MODE_PRIVATE)
        val sessions = sharedPrefs.getStringSet("sessionList", emptySet())?.toList() ?: emptyList()

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, sessions)
        listView.adapter = adapter
    }
}
