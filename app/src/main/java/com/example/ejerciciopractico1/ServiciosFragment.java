package com.example.ejerciciopractico1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class ServiciosFragment extends Fragment {

    public static final String EXTRA_SERVICE_ID = "extra_service_id";

    public ServiciosFragment() {
        super(R.layout.fragment_servicios);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialCardView cardService1 = view.findViewById(R.id.cardService1);
        MaterialCardView cardService2 = view.findViewById(R.id.cardService2);
        MaterialCardView cardService3 = view.findViewById(R.id.cardService3);
        MaterialCardView cardService4 = view.findViewById(R.id.cardService4);

        cardService1.setOnClickListener(v -> openServiceDetail(1));
        cardService2.setOnClickListener(v -> openServiceDetail(2));
        cardService3.setOnClickListener(v -> openServiceDetail(3));
        cardService4.setOnClickListener(v -> openServiceDetail(4));
    }

    private void openServiceDetail(int serviceId) {
        Intent intent = new Intent(requireContext(), ServiceDetailActivity.class);
        intent.putExtra(EXTRA_SERVICE_ID, serviceId);
        startActivity(intent);
    }
}
