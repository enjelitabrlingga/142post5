package com.example.a142post5.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.a142post5.R
import com.example.a142post5.db.Post

class PostAdapter(private var posts: List<Post>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProfile: ImageView = itemView.findViewById(R.id.imgProfile)
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val btnMenu: ImageView = itemView.findViewById(R.id.btnMenu)
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
        val btnLike: ImageView = itemView.findViewById(R.id.btnLike)
        val btnComment: ImageView = itemView.findViewById(R.id.btnComment)
        val btnShare: ImageView = itemView.findViewById(R.id.btnShare)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.tvUsername.text = post.username
        holder.tvCaption.text = post.caption
        holder.imgPost.setImageResource(post.imageResId)
        holder.imgProfile.setImageResource(R.drawable.lany)
    }

    override fun getItemCount(): Int = posts.size

    fun setData(newPosts: List<Post>) {
        posts = newPosts
        notifyDataSetChanged()
    }
}
