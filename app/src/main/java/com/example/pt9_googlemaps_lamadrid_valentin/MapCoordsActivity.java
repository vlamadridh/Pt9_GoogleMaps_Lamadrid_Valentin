package com.example.pt9_googlemaps_lamadrid_valentin;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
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

public class MapCoordsActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_coords);

        // Inicializar el mapa
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        FloatingActionButton fab = findViewById(R.id.fabCoords);
        fab.setOnClickListener(v -> mostrarDialogoCoordenadas());
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        LatLng bcn = new LatLng(41.3851, 2.1734);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(bcn, 10));
    }

    private void mostrarDialogoCoordenadas() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Introduce Coordenadas");


        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText inputLat = new EditText(this);
        inputLat.setHint("Latitud (ej: 40.4168)");
        inputLat.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        layout.addView(inputLat);

        final EditText inputLng = new EditText(this);
        inputLng.setHint("Longitud (ej: -3.7038)");
        inputLng.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        layout.addView(inputLng);

        builder.setView(layout);

        builder.setPositiveButton("Buscar", (dialog, which) -> {

            try {
                double lat = Double.parseDouble(inputLat.getText().toString());
                double lng = Double.parseDouble(inputLng.getText().toString());

                LatLng nuevaPosicion = new LatLng(lat, lng);
                mMap.clear(); // Limpiamos marcadores anteriores
                mMap.addMarker(new MarkerOptions().position(nuevaPosicion).title("Coordenada buscada"));
                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(nuevaPosicion, 12));

            } catch (NumberFormatException e) {
                Toast.makeText(MapCoordsActivity.this, "Error: Coordenadas inválidas", Toast.LENGTH_LONG).show();
            }
        });
        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}