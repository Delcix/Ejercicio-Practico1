package com.example.ejerciciopractico1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class PrincipalFragment extends Fragment {

    public static final String EXTRA_NEWS_ID = "extra_news_id";

    public PrincipalFragment() {
        super(R.layout.fragment_principal);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialCardView cardNews1 = view.findViewById(R.id.cardNews1);
        MaterialCardView cardNews2 = view.findViewById(R.id.cardNews2);
        MaterialCardView cardNews3 = view.findViewById(R.id.cardNews3);
        MaterialCardView cardNews4 = view.findViewById(R.id.cardNews4);

        cardNews1.setOnClickListener(v -> openNewsDetail(1));
        cardNews2.setOnClickListener(v -> openNewsDetail(2));
        cardNews3.setOnClickListener(v -> openNewsDetail(3));
        cardNews4.setOnClickListener(v -> openNewsDetail(4));
    }

    private void openNewsDetail(int newsId) {
        Intent intent = new Intent(requireContext(), NewsDetailActivity.class);
        intent.putExtra(EXTRA_NEWS_ID, newsId);
        startActivity(intent);
    }
}
