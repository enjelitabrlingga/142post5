package com.example.a142post5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a142post5.databinding.ActivityMainBinding
import com.example.a142post5.db.AppDatabase
import com.example.a142post5.db.Post
import com.example.a142post5.ui.PostAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)

        postAdapter = PostAdapter(listOf())
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = postAdapter

        // Ganti drawable sesuai file yang ada di drawable
        val initialPosts = listOf(
            Post(username = "minda_04", caption = "Hari yang menyenangkan!", imageResId = R.drawable.jh),
            Post(username = "rubi_community", caption = "Edukasi anak SD 💚", imageResId = R.drawable.kai),
            Post(username = "gamer123", caption = "Menang turnamen TFT!", imageResId = R.drawable.tft),
            Post(username = "lany_01", caption = "Liburan seru kemarin 😎", imageResId = R.drawable.lany)
        )

        val dao = db.postDao()
        if (dao.getAllPosts().isEmpty()) {
            initialPosts.forEach { dao.insertPost(it) }
        }

        loadPosts()
    }

    private fun loadPosts() {
        val posts = db.postDao().getAllPosts()
        postAdapter.setData(posts)
    }
}
