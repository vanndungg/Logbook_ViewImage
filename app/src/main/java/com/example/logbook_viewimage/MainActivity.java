package com.example.logbook_viewimage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPagerImage;
    private Button btnBack, btnNext;

    private List<Integer> photoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        photoList = Arrays.asList(
                R.drawable.image1,
                R.drawable.image2,
                R.drawable.image3,
                R.drawable.image4,
                R.drawable.image5,
                R.drawable.image6
        );

        viewPagerImage = findViewById(R.id.viewPagerImage);
        btnBack = findViewById(R.id.btnBack);
        btnNext = findViewById(R.id.btnNext);

        PhotoAdapter adapter = new PhotoAdapter(photoList);
        viewPagerImage.setAdapter(adapter);

        btnNext.setOnClickListener(v -> {
            int current = viewPagerImage.getCurrentItem();
            int total = adapter.getItemCount();

            int nextItem = (current + 1) % total;
            viewPagerImage.setCurrentItem(nextItem, true);
        });

        btnBack.setOnClickListener(v -> {
            int current = viewPagerImage.getCurrentItem();
            int total = adapter.getItemCount();

            if (current == 0) {
                viewPagerImage.setCurrentItem(total - 1, true);
            } else {
                viewPagerImage.setCurrentItem(current - 1, true);
            }
        });

        viewPagerImage.setPageTransformer(new ZoomOutPageTransformer());
    }

    public class PhotoAdapter extends RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder> {

        private final List<Integer> mListPhoto;

        public PhotoAdapter(List<Integer> list) {
            this.mListPhoto = list;
        }

        @NonNull
        @Override
        public PhotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_photo, parent, false);
            return new PhotoViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull PhotoViewHolder holder, int position) {
            int resourceId = mListPhoto.get(position);
            holder.imgPhoto.setImageResource(resourceId);
        }

        @Override
        public int getItemCount() {
            return mListPhoto != null ? mListPhoto.size() : 0;
        }

        public class PhotoViewHolder extends RecyclerView.ViewHolder {
            ImageView imgPhoto;

            public PhotoViewHolder(@NonNull View itemView) {
                super(itemView);
                imgPhoto = itemView.findViewById(R.id.imgPhoto);
            }
        }
    }

    public class ZoomOutPageTransformer implements ViewPager2.PageTransformer {
        private static final float MIN_SCALE = 0.85f;
        private static final float MIN_ALPHA = 0.5f;

        public void transformPage(View view, float position) {
            int pageWidth = view.getWidth();
            int pageHeight = view.getHeight();

            if (position < -1) {
                view.setAlpha(0f);
            } else if (position <= 1) {
                float scaleFactor = Math.max(MIN_SCALE, 1 - Math.abs(position));
                float vertMargin = pageHeight * (1 - scaleFactor) / 2;
                float horzMargin = pageWidth * (1 - scaleFactor) / 2;
                if (position < 0) {
                    view.setTranslationX(horzMargin - vertMargin / 2);
                } else {
                    view.setTranslationX(-horzMargin + vertMargin / 2);
                }
                view.setScaleX(scaleFactor);
                view.setScaleY(scaleFactor);
                view.setAlpha(MIN_ALPHA + (scaleFactor - MIN_SCALE) / (1 - MIN_SCALE) * (1 - MIN_ALPHA));
            } else {
                view.setAlpha(0f);
            }
        }
    }
}