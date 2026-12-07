package com.example.notepad

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import java.io.File

// Simple notepad test - one screen, one text box, save to a plain text file.
// No photo, no auto-edit, no network, no permissions.
class NotepadActivity : Activity() {
    private lateinit var editText: EditText
    private val fileName = "note.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        editText = EditText(this)
        val saveButton = Button(this)
        saveButton.text = "Save"
        saveButton.setOnClickListener {
            File(filesDir, fileName).writeText(editText.text.toString())
        }
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.addView(editText)
        layout.addView(saveButton)
        setContentView(layout)
        val file = File(filesDir, fileName)
        if (file.exists()) {
            editText.setText(file.readText())
        }
    }
}
