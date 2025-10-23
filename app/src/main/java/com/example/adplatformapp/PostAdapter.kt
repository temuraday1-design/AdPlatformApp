package com.example.adplatformapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class PostAdapter : ListAdapter<Post, PostAdapter.PostViewHolder>(DiffCallback()) {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val contentTv: TextView = itemView.findViewById(R.id.textViewContent)
        val timestampTv: TextView = itemView.findViewById(R.id.textViewTimestamp)
        val imageIv: ImageView = itemView.findViewById(R.id.imageViewPost)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = getItem(position)
        holder.contentTv.text = post.content

        val sdf = SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault())
        holder.timestampTv.text = sdf.format(Date(post.timestamp))

        // Егер сурет болса көрсету
        if (post.imageUrl != null) {
            // Glide немесе Picasso арқылы суретті жүктеуге болады
            holder.imageIv.visibility = View.VISIBLE
        } else {
            holder.imageIv.visibility = View.GONE
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Post>() {
        override fun areItemsTheSame(oldItem: Post, newItem: Post) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Post, newItem: Post) = oldItem == newItem
    }
}
