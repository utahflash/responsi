package com.example.mynotes

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val title = findViewById<EditText>(R.id.etTitle)
        val content = findViewById<EditText>(R.id.etContent)
        val rgPriority = findViewById<RadioGroup>(R.id.rgPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val selectedPriority = findViewById<RadioButton>(
                rgPriority.checkedRadioButtonId
            ).text.toString()

            NoteRepository.noteList.add(
                Note(title.text.toString(), content.text.toString(), selectedPriority)
            )
            finish()
        }
    }
}
