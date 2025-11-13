package com.example.mynotes

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        findViewById<TextView>(R.id.tvDetailTitle).text = intent.getStringExtra("title")
        findViewById<TextView>(R.id.tvDetailContent).text = intent.getStringExtra("content")
        findViewById<TextView>(R.id.tvDetailPriority).text = intent.getStringExtra("priority")
    }
}
