package com.example.ejerciciopractico1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class ServiceDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_detail);

        TextView txtServiceTitle = findViewById(R.id.txtServiceDetailTitle);
        TextView txtServiceDescription = findViewById(R.id.txtServiceDetailDescription);
        MaterialButton btnBack = findViewById(R.id.btnBackToServices);

        int serviceId = getIntent().getIntExtra(ServiciosFragment.EXTRA_SERVICE_ID, 1);

        ServiceContent serviceContent = getServiceContent(serviceId);
        txtServiceTitle.setText(serviceContent.titleRes);
        txtServiceDescription.setText(serviceContent.descriptionRes);

        btnBack.setOnClickListener(v -> finish());
    }

    private ServiceContent getServiceContent(int serviceId) {
        if (serviceId == 2) {
            return new ServiceContent(R.string.service_title_2, R.string.service_detail_2);
        }
        if (serviceId == 3) {
            return new ServiceContent(R.string.service_title_3, R.string.service_detail_3);
        }
        if (serviceId == 4) {
            return new ServiceContent(R.string.service_title_4, R.string.service_detail_4);
        }
        return new ServiceContent(R.string.service_title_1, R.string.service_detail_1);
    }

    private static class ServiceContent {
        @StringRes
        private final int titleRes;
        @StringRes
        private final int descriptionRes;

        private ServiceContent(int titleRes, int descriptionRes) {
            this.titleRes = titleRes;
            this.descriptionRes = descriptionRes;
        }
    }
}
