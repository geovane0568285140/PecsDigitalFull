package com.example.pecsdigital

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PecsAdapter(
    private val items: List<PecsItem>,
    private val onClick: (PecsItem) -> Unit
) : RecyclerView.Adapter<PecsAdapter.BaseViewHolder>() {

    enum class Mode { GRID, LIST }
    var mode: Mode = Mode.GRID

    override fun getItemViewType(position: Int): Int = when (mode) {
        Mode.GRID -> 0
        Mode.LIST -> 1
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == 0) {
            val v = inflater.inflate(R.layout.item_grid, parent, false)
            GridVH(v)
        } else {
            val v = inflater.inflate(R.layout.item_list, parent, false)
            ListVH(v)
        }
    }

    override fun onBindViewHolder(holder: BaseViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item)
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size

    abstract class BaseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        abstract fun bind(item: PecsItem)
    }

    class GridVH(itemView: View) : BaseViewHolder(itemView) {
        private val img: ImageView = itemView.findViewById(R.id.imgIcon)
        private val txt: TextView = itemView.findViewById(R.id.txtLabel)
        override fun bind(item: PecsItem) {
            img.setImageResource(item.drawableRes)
            txt.text = item.label
        }
    }

    class ListVH(itemView: View) : BaseViewHolder(itemView) {
        private val img: ImageView = itemView.findViewById(R.id.imgIcon)
        private val txt: TextView = itemView.findViewById(R.id.txtLabel)
        override fun bind(item: PecsItem) {
            img.setImageResource(item.drawableRes)
            txt.text = item.label
        }
    }
}
