package com.example.javamaps;

import androidx.fragment.app.FragmentActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private EditText latInput, lngInput;
    private Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // pastikan sama dengan nama XML

        latInput = findViewById(R.id.latInput);
        lngInput = findViewById(R.id.lngInput);
        btnGo = findViewById(R.id.btnGo);

        // Initialize map fragment
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Ketika tombol Go ditekan
        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveToLocation();
            }
        });
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Default ke ITS
        LatLng its = new LatLng(-7.281969, 112.795319);
        mMap.addMarker(new MarkerOptions().position(its).title("ITS Surabaya"));
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(its, 15));
    }

    private void moveToLocation() {
        if (mMap == null) return;

        String latStr = latInput.getText().toString();
        String lngStr = lngInput.getText().toString();

        if (latStr.isEmpty() || lngStr.isEmpty()) {
            Toast.makeText(this, "Masukkan latitude dan longitude", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double lat = Double.parseDouble(latStr);
            double lng = Double.parseDouble(lngStr);
            LatLng target = new LatLng(lat, lng);

            mMap.clear();
            mMap.addMarker(new MarkerOptions().position(target).title("Lokasi yang kamu masukkan"));
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(target, 15));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Format tidak valid", Toast.LENGTH_SHORT).show();
        }
    }
}
