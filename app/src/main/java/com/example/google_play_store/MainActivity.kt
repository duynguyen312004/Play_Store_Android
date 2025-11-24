package com.example.google_play_store

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMain: RecyclerView = findViewById(R.id.rvMain)

        // 1. Tạo dữ liệu giả cho Apps
        // Vì chưa có ảnh, dùng tạm R.drawable.ic_launcher_foreground
        val listApps1 = listOf(
            AppModel("Facebook", "4.6 ★", R.drawable.ic_launcher_foreground),
            AppModel("Messenger", "4.2 ★", R.drawable.ic_launcher_foreground),
            AppModel("Instagram", "4.5 ★", R.drawable.ic_launcher_foreground),
            AppModel("TikTok", "4.8 ★", R.drawable.ic_launcher_foreground)
        )

        val listApps2 = listOf(
            AppModel("Zalo", "4.4 ★", R.drawable.ic_launcher_foreground),
            AppModel("Momo", "4.7 ★", R.drawable.ic_launcher_foreground),
            AppModel("Baemin", "4.9 ★", R.drawable.ic_launcher_foreground),
            AppModel("Grab", "4.5 ★", R.drawable.ic_launcher_foreground)
        )

        // 2. Tạo dữ liệu cho Categories (Mỗi category chứa 1 list app)
        val categories = listOf(
            CategoryModel("Suggested for you", listApps1),
            CategoryModel("Recommended for you", listApps2),
            CategoryModel("New & updated apps", listApps1), // Dùng lại list 1 cho đỡ mất công tạo
            CategoryModel("Based on your recent activity", listApps2)
        )

        // 3. Setup Adapter chính (Dọc)
        val categoryAdapter = CategoryAdapter(categories)
        rvMain.adapter = categoryAdapter
        rvMain.layoutManager = LinearLayoutManager(this)
    }
}