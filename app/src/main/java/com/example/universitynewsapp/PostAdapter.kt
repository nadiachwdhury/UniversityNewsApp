package com.example.universitynewsapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.universitynewsapp.models.Post

class PostAdapter(private val onItemClick: (Post) -> Unit) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private var posts = listOf<Post>()

    fun submitList(newPosts: List<Post>) {
        posts = newPosts
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.bind(post)
        holder.itemView.setOnClickListener { onItemClick(post) }
    }

    override fun getItemCount() = posts.size

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleTextView: TextView = itemView.findViewById(R.id.postTitle)
        private val bodyTextView: TextView = itemView.findViewById(R.id.postBody)
        private val userIdBadge: TextView = itemView.findViewById(R.id.userIdBadge)
        private val postIdTextView: TextView = itemView.findViewById(R.id.postId)

        fun bind(post: Post) {
            titleTextView.text = post.title
            bodyTextView.text = post.body
            userIdBadge.text = "User ID: ${post.userId}"
            postIdTextView.text = "Post ID: ${post.id}"
        }
    }
}