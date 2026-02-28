package com.example.appkyuc
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.appkyuc.R
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Cập nhật ngày tháng hiện tại lên thẻ "Today"
        updateCurrentDate()

        // 2. Xử lý sự kiện các nút bấm (Add, Search)
        setupClickListeners()

        // 3. Xử lý thanh điều hướng dưới (Bottom Navigation)
        setupBottomNavigation()
    }

    private fun updateCurrentDate() {
        // Tìm thẻ Text hiển thị ngày (Nếu bạn chưa đặt ID trong XML thì bước này tạm bỏ qua)
        // Ví dụ này giả định bạn muốn hiển thị ngày thực tế
        val currentDate = SimpleDateFormat("d 'tháng' M, yyyy", Locale("vi", "VN")).format(Date())
        // Toast.makeText(this, "Hôm nay là: $currentDate", Toast.LENGTH_SHORT).show()
    }

    private fun setupClickListeners() {
        // --- Nút Thêm mới (+) ---
        val iconAdd = findViewById<ImageView>(R.id.iconAdd)
        iconAdd.setOnClickListener {
            // Chuyển sang màn hình Thêm Ký ức (AddMemoryActivity)
            // val intent = Intent(this, AddMemoryActivity::class.java)
            // startActivity(intent)

            // Tạm thời hiện thông báo
            val intent = Intent(this, AddMemoryActivity::class.java)
            startActivity(intent)
            Toast.makeText(this, "Mở màn hình viết nhật ký!", Toast.LENGTH_SHORT).show()
        }

        // --- Nút Tìm kiếm ---
        val iconSearch = findViewById<ImageView>(R.id.iconSearch)
        iconSearch.setOnClickListener {
            Toast.makeText(this, "Chức năng tìm kiếm đang phát triển", Toast.LENGTH_SHORT).show()
        }

        // --- Avatar ---
        val imgAvatarWrapper = findViewById<CardView>(R.id.imgAvatarWrapper)
        imgAvatarWrapper.setOnClickListener {
            Toast.makeText(this, "Mở trang cá nhân", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_journey -> {
                    // Đang ở trang chủ, có thể cuộn lên đầu trang
                    true
                }
                R.id.nav_media -> {
                    Toast.makeText(this, "Xem Thư viện ảnh", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_coach -> {
                    Toast.makeText(this, "Xem thêm", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }

}