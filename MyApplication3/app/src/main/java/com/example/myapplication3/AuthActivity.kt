package com.example.myapplication3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_auth)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val loginEdit: EditText = findViewById(R.id.login)
        val passEdit: EditText = findViewById(R.id.pass)
        val signinButton: Button = findViewById(R.id.signin)
        val registerButton: TextView = findViewById(R.id.toRegister)

        registerButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        signinButton.setOnClickListener {
            val login = loginEdit.text.toString().trim()
            val pass = passEdit.text.toString().trim()

            if (login == "" || pass == "")
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_LONG).show()
            else {
                if (!DBManager(this, null).getUser(login, pass)) {
                    Toast.makeText(this, "Вход успешен", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, ItemsActivity::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Вход не удался", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}