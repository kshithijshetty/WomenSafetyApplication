package com.example.womensafetyapp2;

import static android.graphics.Color.GREEN;
import static android.graphics.Color.RED;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.ar.sceneform.rendering.Color;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private FusedLocationProviderClient fusedLocationClient;
    private LocationCallback locationCallback;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button emergencyCallButton = findViewById(R.id.emergencyCallButton);
        Button liveLocationButton = findViewById(R.id.liveLocationButton);
        Button sendAlertButton = findViewById(R.id.sendAlertButton);
        Button openWebPageButton = findViewById(R.id.openWebPageButton);
        Button openGoogleFormButton = findViewById(R.id.openGoogleFormButton);
        Button registrationButton = findViewById(R.id.registrationButton);

        emergencyCallButton.setOnClickListener(view -> makeEmergencyCall());
        liveLocationButton.setOnClickListener(view -> trackLiveLocation());
        sendAlertButton.setOnClickListener(view -> sendAlertMessage());
        openWebPageButton.setOnClickListener(view -> openWebPage());
        openGoogleFormButton.setOnClickListener(view -> openGoogleForm());
        registrationButton.setOnClickListener(view -> openRegistrationPage());

        // Initialize FusedLocationProviderClient
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                for (Location location : locationResult.getLocations()) {
                    // Handle location updates here
                    Toast.makeText(MainActivity.this, "Location: " + location.getLatitude() + ", " + location.getLongitude(), Toast.LENGTH_SHORT).show();
                }
            }
        };
    }

    private void makeEmergencyCall() {
        Intent callIntent = new Intent(Intent.ACTION_DIAL);
        callIntent.setData(Uri.parse("tel:100")); // Replace with actual emergency number
        startActivity(callIntent);
    }

    private void trackLiveLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            requestLocationUpdates();
        }
    }

    @SuppressLint("MissingPermission")
    private void requestLocationUpdates() {
        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setInterval(10000); // 10 seconds
        locationRequest.setFastestInterval(5000); // 5 seconds
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, null);
    }

    private void sendAlertMessage() {
        // Change the background color to red
        getWindow().getDecorView().setBackgroundColor(RED);
    }

    private void openWebPage() {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://paladinsecurity.com/safety-tips/for-women/"));
        startActivity(browserIntent);
    }

    private void openGoogleForm() {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://forms.gle/i9weKErxHboug36t9"));
        startActivity(browserIntent);
    }

    @OptIn(markerClass = UnstableApi.class)
    private void openRegistrationPage() {
        try {

            Intent registrationIntent = new Intent(this, RegistrationActivity.class);
            startActivity(registrationIntent);
            //getWindow().getDecorView().setBackgroundColor(RED);
        } catch (ActivityNotFoundException e) {
            Log.e("MainActivity", "RegistrationActivity not found", e);
            // Handle the exception, e.g., show an error message to the user
            //getWindow().getDecorView().setBackgroundColor(GREEN);
        }
    }
    @Override
    protected void onPause() {
        super.onPause();
        fusedLocationClient.removeLocationUpdates(locationCallback);
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                requestLocationUpdates();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

}
