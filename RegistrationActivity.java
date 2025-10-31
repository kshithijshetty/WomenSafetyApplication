package com.example.womensafetyapp2;

import static android.graphics.Color.GREEN;
import static android.graphics.Color.RED;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.OptIn;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;

public class RegistrationActivity extends AppCompatActivity {

    private EditText usernameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        usernameEditText = findViewById(R.id.usernameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(view -> registerUser());
    }

    @OptIn(markerClass = UnstableApi.class)
    private void registerUser() {
        String username = usernameEditText.getText().toString();
        String email = emailEditText.getText().toString();
        String password = passwordEditText.getText().toString();

        // Here you can add your registration logic (e.g., database storage)

        // For demonstration, we'll show a toast message
        Toast.makeText(this, "Registered: " + username, Toast.LENGTH_SHORT).show();
        Log.d("RegistrationActivity", "Starting LoginActivity");
        Intent loginIntent = new Intent(this, LoginActivity.class);
        getWindow().getDecorView().setBackgroundColor(GREEN);

        //loginIntent.putExtra("background_color", "green");
        startActivity(loginIntent);
        // Optionally, you can finish the activity and return to MainActivity
        finish();

    }
}
