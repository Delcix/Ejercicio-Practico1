package com.example.ejerciciopractico1;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ContactosFragment extends Fragment {

    public ContactosFragment() {
        super(R.layout.fragment_contactos);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnLlamar = view.findViewById(R.id.btnLlamar);
        Button btnCorreo = view.findViewById(R.id.btnCorreo);
        Button btnWhatsapp = view.findViewById(R.id.btnWhatsapp);
        Button btnFacebook = view.findViewById(R.id.btnFacebook);
        Button btnInstagram = view.findViewById(R.id.btnInstagram);

        btnLlamar.setOnClickListener(v -> openDialer(getString(R.string.contact_phone_number)));
        btnCorreo.setOnClickListener(v -> openEmail(
                getString(R.string.contact_email_address),
                getString(R.string.contact_email_subject)
        ));
        btnWhatsapp.setOnClickListener(v -> openUrl(getString(R.string.contact_whatsapp_url)));
        btnFacebook.setOnClickListener(v -> openUrl(getString(R.string.contact_facebook_url)));
        btnInstagram.setOnClickListener(v -> openUrl(getString(R.string.contact_instagram_url)));
    }

    private void openDialer(String phoneNumber) {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phoneNumber));
        launchIntent(intent);
    }

    private void openEmail(String email, String subject) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:" + email));
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        launchIntent(intent);
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        launchIntent(intent);
    }

    private void launchIntent(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(requireContext(), R.string.error_no_app_available, Toast.LENGTH_SHORT).show();
        }
    }
}
