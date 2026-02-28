package com.example.appkyuc

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button // Đảm bảo đã import Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddMemoryActivity : AppCompatActivity() {

    private lateinit var tvDateSelect: TextView
    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_memory)


        tvDateSelect = findViewById(R.id.tvDateSelect)
        val etContent = findViewById<EditText>(R.id.etContent)
        val actionGallery = findViewById<ImageView>(R.id.actionGallery)
        val btnSave = findViewById<Button>(R.id.btnSave)
        updateLabel()
        tvDateSelect.setOnClickListener {
            DatePickerDialog(this, { _, year, month, day ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, month)
                calendar.set(Calendar.DAY_OF_MONTH, day)
                updateLabel()
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
        }

        btnSave.setOnClickListener {
            val content = etContent.text.toString()

            if (content.trim().isEmpty()) {
                Toast.makeText(this, "Bạn chưa viết gì cả...", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Đã lưu vào nhật ký!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        actionGallery.setOnClickListener {
            Toast.makeText(this, "Mở thư viện ảnh...", Toast.LENGTH_SHORT).show()
        }

        etContent.requestFocus()
    }

    private fun updateLabel() {
        val myFormat = "'ngày' d 'thg' M, yyyy"
        val sdf = SimpleDateFormat(myFormat, Locale("vi", "VN"))
        tvDateSelect.text = sdf.format(calendar.time)
    }
}