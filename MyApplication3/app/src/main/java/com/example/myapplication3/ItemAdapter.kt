package com.example.myapplication3

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class ItemAdapter(val items: List<Item>, val context: Context): RecyclerView.Adapter<ItemAdapter.MyViewHolder>() {
    class MyViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.item_image)
        val title: TextView = view.findViewById(R.id.item_title)
        val summary: TextView = view.findViewById(R.id.item_summary)
        val price: TextView = view.findViewById(R.id.item_price)
        val button: Button = view.findViewById(R.id.item_button)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_in_list, parent, false)
        return MyViewHolder(view)
    }

    override fun getItemCount(): Int {
        return items.count()
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.title.text = items[position].title
        holder.summary.text = items[position].summary
        holder.price.text = items[position].price.toString()

        val imageId = context.resources.getIdentifier(items[position].image, "drawable", context.packageName)
        holder.image.setImageResource(imageId)

        holder.button.setOnClickListener {
            val intent = Intent(context, ItemActivity::class.java)

            intent.putExtra("itemTitle", items[position].title)
            intent.putExtra("itemDesc", items[position].desc)

            context.startActivity(intent)
        }
    }
}