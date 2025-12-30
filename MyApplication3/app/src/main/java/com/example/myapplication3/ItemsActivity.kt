package com.example.myapplication3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ItemsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_items)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val itemsList: RecyclerView = findViewById(R.id.itemsList)
        val items = arrayListOf<Item>()

        items.add(
            Item(
                1,
                "chai1",
                "Чёрный чай Ассам",
                "Насыщенный индийский чай",
                "Крепкий чёрный чай с богатым вкусом и ароматом. Отлично подходит для утреннего чаепития.",
                350
            )
        )

        items.add(
            Item(
                2,
                "chai2",
                "Зелёный чай Сенча",
                "Классический японский чай",
                "Свежий и лёгкий зелёный чай с травяными нотами и мягким послевкусием.",
                420
            )
        )

        items.add(
            Item(
                3,
                "chai3",
                "Улун Те Гуань Инь",
                "Ароматный полуферментированный чай",
                "Чай улун с цветочным ароматом и мягким сладковатым вкусом.",
                590
            )
        )

        itemsList.layoutManager = LinearLayoutManager(this)
        itemsList.adapter = ItemAdapter(items, this)
    }
}