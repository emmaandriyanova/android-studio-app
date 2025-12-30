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

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val loginEdit: EditText = findViewById(R.id.login)
        val mailEdit: EditText = findViewById(R.id.mail)
        val passEdit: EditText = findViewById(R.id.pass)
        val createButton: Button = findViewById(R.id.create)
        val signInButton: TextView = findViewById(R.id.toLogin)

        signInButton.setOnClickListener {
            val intent = Intent(this, AuthActivity::class.java)
            startActivity(intent)
        }

        createButton.setOnClickListener {
            val login = loginEdit.text.toString().trim()
            val mail = mailEdit.text.toString().trim()
            val pass = passEdit.text.toString().trim()

            if (login == "" || mail == "" || pass == "")
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_LONG).show()
            else {
                val user = User(login, mail, pass)
                DBManager(this, null).addUser(user)
                Toast.makeText(this, "Добавлен пользователь", Toast.LENGTH_SHORT).show()

                loginEdit.text.clear()
                mailEdit.text.clear()
                passEdit.text.clear()
            }
        }
    }
}