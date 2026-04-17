package com.example.ejerciciopractico1;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class UbicacionFragment extends Fragment implements OnMapReadyCallback,
        GoogleMap.OnMapClickListener,
        GoogleMap.OnMapLongClickListener {

    private static final LatLng LOCAL_COORDS = new LatLng(13.6929, -89.2182);

    private TextView txtLatitudeValue;
    private TextView txtLongitudeValue;
    private MapView mapView;
    private GoogleMap googleMap;

    public UbicacionFragment() {
        super(R.layout.fragment_ubicacion);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        txtLatitudeValue = view.findViewById(R.id.txtLatitudeValue);
        txtLongitudeValue = view.findViewById(R.id.txtLongitudeValue);
        mapView = view.findViewById(R.id.mapView);

        if (mapView != null) {
            mapView.onCreate(savedInstanceState);
            mapView.getMapAsync(this);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        if (mapView != null) {
            mapView.onStart();
        }
    }

    @Override
    public void onStop() {
        if (mapView != null) {
            mapView.onStop();
        }
        super.onStop();
    }

    @Override
    public void onPause() {
        if (mapView != null) {
            mapView.onPause();
        }
        super.onPause();
    }

    @Override
    public void onDestroyView() {
        if (mapView != null) {
            mapView.onDestroy();
            mapView = null;
        }
        googleMap = null;
        super.onDestroyView();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        if (mapView != null) {
            mapView.onLowMemory();
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (mapView != null) {
            mapView.onSaveInstanceState(outState);
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap map) {
        if (!isAdded()) {
            return;
        }

        googleMap = map;
        googleMap.setOnMapClickListener(this);
        googleMap.setOnMapLongClickListener(this);

        googleMap.addMarker(new MarkerOptions()
                .position(LOCAL_COORDS)
                .title(getString(R.string.location_marker_title)));

        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(LOCAL_COORDS, 15f));
        updateCoordinateViews(LOCAL_COORDS);
    }

    @Override
    public void onMapClick(@NonNull LatLng latLng) {
        updateCoordinateViews(latLng);
    }

    @Override
    public void onMapLongClick(@NonNull LatLng latLng) {
        if (googleMap != null) {
            googleMap.clear();
            googleMap.addMarker(new MarkerOptions()
                    .position(latLng)
                    .title(getString(R.string.location_selected_point)));
        }
        updateCoordinateViews(latLng);
    }

    private void updateCoordinateViews(LatLng latLng) {
        txtLatitudeValue.setText(getString(R.string.location_latitude_value, latLng.latitude));
        txtLongitudeValue.setText(getString(R.string.location_longitude_value, latLng.longitude));
    }
}
