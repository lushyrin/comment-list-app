package com.example.mobprog_final.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobprog_final.R
import com.example.mobprog_final.data.api.RetrofitClient
import com.example.mobprog_final.data.model.Comment
import com.example.mobprog_final.databinding.ActivityMainBinding
import com.example.mobprog_final.ui.adapter.CommentAdapter
import kotlinx.coroutines.launch

/**
 * Main Activity displaying list of comments fetched from JSONPlaceholder API
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var commentAdapter: CommentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSwipeRefresh()
        setupRetryButton()
        
        // Initial data load
        fetchComments()
    }

    private fun setupRecyclerView() {
        commentAdapter = CommentAdapter { comment ->
            navigateToDetail(comment)
        }
        
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = commentAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.apply {
            setColorSchemeResources(R.color.text_secondary)
            setProgressBackgroundColorSchemeResource(R.color.white)
            setOnRefreshListener {
                fetchComments()
            }
        }
    }

    private fun setupRetryButton() {
        binding.btnRetry.setOnClickListener {
            fetchComments()
        }
    }

    private fun fetchComments() {
        lifecycleScope.launch {
            showLoading()
            
            try {
                val response = RetrofitClient.commentApiService.getComments()
                
                if (response.isSuccessful && response.body() != null) {
                    val comments = response.body()!!
                    showContent(comments)
                } else {
                    showError("Error: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                showError("Network error: ${e.localizedMessage}")
            }
        }
    }

    private fun showLoading() {
        binding.apply {
            loadingView.visibility = View.VISIBLE
            errorView.visibility = View.GONE
            recyclerView.visibility = View.GONE
            tvStatus.text = getString(R.string.status_loading)
            tvStatus.setTextColor(getColor(R.color.text_secondary))
        }
    }

    private fun showContent(comments: List<Comment>) {
        binding.apply {
            swipeRefresh.isRefreshing = false
            loadingView.visibility = View.GONE
            errorView.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            
            // Update stats
            tvTotalCount.text = getString(R.string.total_comments, comments.size)
            tvStatus.text = getString(R.string.status_ready)
            tvStatus.setTextColor(getColor(R.color.text_secondary))
        }
        
        commentAdapter.submitList(comments)
    }

    private fun showError(message: String) {
        binding.apply {
            swipeRefresh.isRefreshing = false
            loadingView.visibility = View.GONE
            errorView.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
            tvError.text = message
            tvStatus.text = "Error"
            tvStatus.setTextColor(getColor(R.color.error_color))
        }
        
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun navigateToDetail(comment: Comment) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_COMMENT, comment)
        }
        startActivity(intent)
    }
}
