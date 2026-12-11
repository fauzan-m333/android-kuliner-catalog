package com.example.katalogkuliner.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.katalogkuliner.databinding.ItemMenuBinding
import com.example.katalogkuliner.model.MenuItem

class MenuAdapter(
    private val items: List<MenuItem>,
    private val onClick: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(val binding: ItemMenuBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = ItemMenuBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MenuViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            itemTitle.setText(item.name)
            itemSummary.setText(item.summary)
            itemImage.setImageResource(item.image)
            itemImage.contentDescription = root.context.getString(item.name)
            root.setOnClickListener { onClick(item) }
        }
    }
}
