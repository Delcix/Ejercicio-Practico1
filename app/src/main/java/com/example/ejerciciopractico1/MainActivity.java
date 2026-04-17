package com.example.ejerciciopractico1;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

   @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            Fragment fragment;

            if (itemId == R.id.menu_principal) {
                fragment = new PrincipalFragment();
            } else if (itemId == R.id.menu_clientes) {
                fragment = new ClientesFragment();
            } else if (itemId == R.id.menu_servicios) {
                fragment = new ServiciosFragment();
            } else if (itemId == R.id.menu_contactos) {
                fragment = new ContactosFragment();
            } else if (itemId == R.id.menu_ubicacion) {
                fragment = new UbicacionFragment();
            } else {
                return false;
            }

            loadFragment(fragment);
            return true;
        });

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.menu_principal);
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.mainContainer, fragment)
                .commit();
    }
}
