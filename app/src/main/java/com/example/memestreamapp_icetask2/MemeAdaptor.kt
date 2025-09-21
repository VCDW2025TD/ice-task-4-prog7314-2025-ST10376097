package com.example.memestreamapp_icetask2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.memestreamapp_icetask2.data.Meme

class MemeAdapter(
    private val memes: List<Meme>
) : RecyclerView.Adapter<MemeAdapter.MemeViewHolder>() {

    class MemeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageMeme: ImageView = itemView.findViewById(R.id.imageMeme)
        val textMemeCaption: TextView = itemView.findViewById(R.id.textMemeCaption)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meme, parent, false)
        return MemeViewHolder(view)
    }

    override fun onBindViewHolder(holder: MemeViewHolder, position: Int) {
        val meme = memes[position]

        Glide.with(holder.itemView.context)
            .load(meme.imageUrl)
            .into(holder.imageMeme)

        holder.textMemeCaption.text = meme.caption

        holder.imageMeme.contentDescription = "Meme image: ${meme.caption}"
        holder.textMemeCaption.contentDescription = "Caption: ${meme.caption}"
    }

    override fun getItemCount() = memes.size
}
