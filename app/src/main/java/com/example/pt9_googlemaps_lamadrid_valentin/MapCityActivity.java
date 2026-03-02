package com.example.pt9_googlemaps_lamadrid_valentin;

import android.app.AlertDialog;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapCityActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_city);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.mapCity);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        FloatingActionButton fab = findViewById(R.id.fabCity);
        fab.setOnClickListener(v -> mostrarDialogoPoblacion());
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        LatLng madrid = new LatLng(40.4168, -3.7038);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(madrid, 6)); // Vista general
    }

    private void mostrarDialogoPoblacion() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Introduce una Población");

        final EditText inputCity = new EditText(this);
        inputCity.setHint("Ej: Barcelona, Tokyo, New York...");

        LinearLayout layout = new LinearLayout(this);
        layout.setPadding(50, 20, 50, 20);
        layout.addView(inputCity);
        builder.setView(layout);

        builder.setPositiveButton("Buscar", (dialog, which) -> {
            String cityName = inputCity.getText().toString();
            buscarConGeocoder(cityName);
        });
        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void buscarConGeocoder(String poblacion) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {

            List<Address> addresses = geocoder.getFromLocationName(poblacion, 1);

            if (addresses != null && !addresses.isEmpty()) {
                Address direccionEncontrada = addresses.get(0);
                LatLng latLng = new LatLng(direccionEncontrada.getLatitude(), direccionEncontrada.getLongitude());

                mMap.clear();
                mMap.addMarker(new MarkerOptions().position(latLng).title(poblacion));
                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12));
            } else {
                Toast.makeText(this, "Error: Población no encontrada", Toast.LENGTH_LONG).show();
            }
        } catch (IOException e) {

            Toast.makeText(this, "Error de red al buscar la ubicación", Toast.LENGTH_LONG).show();
        }
    }
}