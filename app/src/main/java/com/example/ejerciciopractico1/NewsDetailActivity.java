package com.example.ejerciciopractico1;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class NewsDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news_detail);

        ImageView imgNews = findViewById(R.id.imgNewsDetail);
        TextView txtNewsTitle = findViewById(R.id.txtNewsDetailTitle);
        TextView txtNewsDescription = findViewById(R.id.txtNewsDetailDescription);
        MaterialButton btnBack = findViewById(R.id.btnBackToNews);

        int newsId = getIntent().getIntExtra(PrincipalFragment.EXTRA_NEWS_ID, 1);
        NewsContent newsContent = getNewsContent(newsId);

        imgNews.setImageResource(newsContent.imageRes);
        txtNewsTitle.setText(newsContent.titleRes);
        txtNewsDescription.setText(newsContent.descriptionRes);

        btnBack.setOnClickListener(v -> finish());
    }

    private NewsContent getNewsContent(int newsId) {
        if (newsId == 2) {
            return new NewsContent(R.drawable.champions, R.string.home_news_2_title, R.string.news_detail_2);
        }
        if (newsId == 3) {
            return new NewsContent(R.drawable.donald_trump, R.string.home_news_3_title, R.string.news_detail_3);
        }
        if (newsId == 4) {
            return new NewsContent(R.drawable.petroleo, R.string.home_news_4_title, R.string.news_detail_4);
        }
        return new NewsContent(R.drawable.bra_vs_pan, R.string.home_news_1_title, R.string.news_detail_1);
    }

    private static class NewsContent {
        @DrawableRes
        private final int imageRes;
        @StringRes
        private final int titleRes;
        @StringRes
        private final int descriptionRes;

        private NewsContent(int imageRes, int titleRes, int descriptionRes) {
            this.imageRes = imageRes;
            this.titleRes = titleRes;
            this.descriptionRes = descriptionRes;
        }
    }
}
