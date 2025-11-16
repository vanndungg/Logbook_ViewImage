package com.example.logbook_viewimage;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // 1. Khai báo biến
    private ImageView imageView;
    private Button btnPrevious, btnNext;

    // Mảng (array) chứa ID của các ảnh trong 'drawable'
    private int[] imageResources;

    // Biến theo dõi vị trí (index) của ảnh hiện tại
    private int currentImageIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Khởi tạo mảng ảnh
        // THAY TÊN CÁC ẢNH CỦA BẠN VÀO ĐÂY
        imageResources = new int[] {
                R.drawable.image1,
                R.drawable.image2,
                R.drawable.image3,
                R.drawable.image4,
                R.drawable.image5,
                R.drawable.image6
                // Thêm bao nhiêu ảnh tùy thích
        };

        // 3. Ánh xạ (link) các biến với component trong XML
        imageView = findViewById(R.id.imageView);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);

        // 4. Hiển thị ảnh đầu tiên
        updateImage();

        // 5. Gán sự kiện click cho nút Next
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Tăng index lên 1
                currentImageIndex++;

                // Nếu index vượt quá số lượng ảnh, quay về ảnh đầu tiên (index = 0)
                if (currentImageIndex >= imageResources.length) {
                    currentImageIndex = 0;
                }
                updateImage(); // Cập nhật ảnh
            }
        });

        // 6. Gán sự kiện click cho nút Previous
        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Giảm index đi 1
                currentImageIndex--;

                // Nếu index nhỏ hơn 0, quay về ảnh cuối cùng
                if (currentImageIndex < 0) {
                    currentImageIndex = imageResources.length - 1;
                }
                updateImage(); // Cập nhật ảnh
            }
        });
    }

    // Hàm riêng để cập nhật ảnh trên ImageView
    private void updateImage() {
        imageView.setImageResource(imageResources[currentImageIndex]);
    }
}