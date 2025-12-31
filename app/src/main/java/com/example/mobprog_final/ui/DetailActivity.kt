package com.example.mobprog_final.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mobprog_final.data.model.Comment
import com.example.mobprog_final.databinding.ActivityDetailBinding

/**
 * Detail Activity showing full comment information and student credentials
 */
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_COMMENT = "extra_comment"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBackButton()
        displayComment()
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun displayComment() {
        @Suppress("DEPRECATION")
        val comment = intent.getSerializableExtra(EXTRA_COMMENT) as? Comment
        
        comment?.let {
            binding.apply {
                // Comment info
                tvCommentId.text = String.format("#%03d", it.id)
                tvPostId.text = it.postId.toString()
                
                // Content
                tvName.text = it.name.replaceFirstChar { char -> char.uppercase() }
                tvEmail.text = it.email
                tvBody.text = it.body
            }
        }
    }
}
