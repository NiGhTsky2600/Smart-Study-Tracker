package com.jayveeP.A.smartstudytracker

import com.jayveeP.A.smartstudytracker.SavedSessionsActivity
import android.content.Intent
import android.widget.Toast
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var timerText: TextView
    private lateinit var subjectInput: EditText
    private lateinit var startStopButton: Button
    private lateinit var resetButton: Button
    private lateinit var saveButton: Button

    private var isRunning = false
    private var seconds = 0

    private val handler = Handler(Looper.getMainLooper())
    private val updateTime = object : Runnable {
        override fun run() {
            val hours = seconds / 3600
            val minutes = (seconds % 3600) / 60
            val secs = seconds % 60
            timerText.text = String.format("%02d:%02d:%02d", hours, minutes, secs)
            if (isRunning) {
                seconds++
                handler.postDelayed(this, 1000)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        timerText = findViewById(R.id.timerText)
        subjectInput = findViewById(R.id.subjectInput)
        startStopButton = findViewById(R.id.startStopButton)
        resetButton = findViewById(R.id.resetButton)
        saveButton = findViewById(R.id.saveButton)
        val viewSessionsButton: Button = findViewById(R.id.viewSessionsButton)
        viewSessionsButton.setOnClickListener {
            val intent = Intent(this, SavedSessionsActivity::class.java)
            startActivity(intent)
        }



        startStopButton.setOnClickListener {
            isRunning = !isRunning
            if (isRunning) {
                handler.post(updateTime)
                startStopButton.text = "Stop Studying"
            } else {
                handler.removeCallbacks(updateTime)
                startStopButton.text = "Start Studying"
            }
        }

        resetButton.setOnClickListener {
            isRunning = false
            handler.removeCallbacks(updateTime)
            seconds = 0
            timerText.text = "00:00:00"
            startStopButton.text = "Start Studying"
        }

        saveButton.setOnClickListener {
            val subject = subjectInput.text.toString().trim()
            val timeSpent = timerText.text.toString()

            if (subject.isNotEmpty()) {
                Toast.makeText(this, "Saved: $subject – $timeSpent", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter a subject name first.", Toast.LENGTH_SHORT).show()
            }


                val sharedPrefs = getSharedPreferences("StudySessions", MODE_PRIVATE)
                val sessions = HashSet(
                    sharedPrefs.getStringSet("sessionList", HashSet()) ?: HashSet()
                )

            val timestamp = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())
            sessions.add("$subject – $timeSpent (Saved on $timestamp)")


            sharedPrefs.edit().putStringSet("sessionList", sessions).apply()


        }


    }
}



