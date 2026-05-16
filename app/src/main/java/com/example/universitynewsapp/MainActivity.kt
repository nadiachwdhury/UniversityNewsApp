package com.example.universitynewsapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar  // Add this import
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope  // Change this (lowercase 'l')
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.universitynewsapp.network.RetrofitClient  // Make sure this matches your class name
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException  // Fix this typo

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var errorText: TextView
    private lateinit var retryButton: Button
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var postAdapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)
        errorText = findViewById(R.id.errorText)
        retryButton = findViewById(R.id.retryButton)
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout)

        // Setup RecyclerView
        postAdapter = PostAdapter { post ->
            Toast.makeText(this, "Clicked: ${post.title}", Toast.LENGTH_SHORT).show()
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = postAdapter

        // Load data
        loadPosts()

        // Setup refresh
        swipeRefreshLayout.setOnRefreshListener {
            loadPosts()
        }

        // Setup retry button
        retryButton.setOnClickListener {
            loadPosts()
        }
    }

    private fun loadPosts() {
        // Show loading
        if (!swipeRefreshLayout.isRefreshing) {
            progressBar.visibility = View.VISIBLE
        }
        recyclerView.visibility = View.GONE
        errorLayout.visibility = View.GONE

        // Fetch data
        lifecycleScope.launch {
            try {
                val posts = RetrofitClient.apiService.getAllPosts()
                postAdapter.submitList(posts)

                progressBar.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                swipeRefreshLayout.isRefreshing = false
            } catch (e: HttpException) {
                showError("Server Error: ${e.code()}")
            } catch (e: IOException) {
                showError("Network Error: Check your internet connection.")
            } catch (e: Exception) {
                showError("Something went wrong: ${e.message}")
            }
        }
    }

    private fun showError(message: String) {
        progressBar.visibility = View.GONE
        recyclerView.visibility = View.GONE
        errorLayout.visibility = View.VISIBLE
        errorText.text = message
        swipeRefreshLayout.isRefreshing = false
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}