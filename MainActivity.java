package com.example.practical;

import androidx.fragment.app.FragmentActivity;
import android.location.Location;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

import java.util.ArrayList;

public class MainActivity extends FragmentActivity implements OnMapReadyCallback {

    GoogleMap mMap;
    ArrayList<LatLng> points = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        mMap.setOnMapLongClickListener(latLng -> {

            // If already 2 points → clear map
            if (points.size() == 2) {
                points.clear();
                mMap.clear();
            }

            // Add new point
            points.add(latLng);

            // Add marker
            mMap.addMarker(new MarkerOptions().position(latLng));

            // If 2 points selected → calculate distance
            if (points.size() == 2) {

                float[] result = new float[1];

                Location.distanceBetween(
                        points.get(0).latitude,
                        points.get(0).longitude,
                        points.get(1).latitude,
                        points.get(1).longitude,
                        result
                );

                float distance = result[0] / 1000;

                Toast.makeText(this,
                        "Distance = " + distance + " KM",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}