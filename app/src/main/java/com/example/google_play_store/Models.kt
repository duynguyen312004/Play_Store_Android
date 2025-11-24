package com.example.google_play_store

// Model cho từng App (Item con)
data class AppModel(
    val appName: String,
    val appRating: String,
    val imageRes: Int // Dùng tạm hình ảnh có sẵn trong project
)

// Model cho từng Nhóm (Item cha)
data class CategoryModel(
    val title: String,
    val apps: List<AppModel>
)