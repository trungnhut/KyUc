package com.example.appkyuc

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtResEmail = findViewById<EditText>(R.id.edtResEmail)
        val edtResPass = findViewById<EditText>(R.id.edtResPass)
        val edtConfirm = findViewById<EditText>(R.id.edtBackPass)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvDangnhapp = findViewById<TextView>(R.id.tvDangnhapp)
        btnRegister.setOnClickListener {
            val email = edtResEmail.text.toString().trim()
            val pass = edtResPass.text.toString().trim()
            val confirm = edtConfirm.text.toString().trim()

            if (email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Vui lòng điền đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass != confirm) {
                Toast.makeText(this, "Mật khẩu nhập lại không khớp", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val sharedPref = getSharedPreferences("UserDB", Context.MODE_PRIVATE)

            if (sharedPref.contains(email)) {
                Toast.makeText(this, "Email này đã tồn tại!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            with(sharedPref.edit()) { putString(email, pass)
                apply()
            }
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
            finish()
        }
        tvDangnhapp.setOnClickListener {
            finish()

        }
    }
}