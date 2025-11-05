package com.example.a142post5.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PostDao {
    @Query("SELECT * FROM Post")
    fun getAllPosts(): List<Post>

    @Insert
    fun insertPost(post: Post)
}
