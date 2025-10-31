package com.example.womensafetyapp2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.OptIn;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameEditText;
    private EditText passwordEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        Button loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @OptIn(markerClass = UnstableApi.class)
            @Override
            public void onClick(View v) {
                // In LoginActivity
                String enteredUsername = usernameEditText.getText().toString().trim().toLowerCase(); // Normalize case
                String enteredPassword = passwordEditText.getText().toString().trim();

// Retrieve stored credentials (assuming SharedPreferences)
                SharedPreferences sharedPreferences = getSharedPreferences("user_data", MODE_PRIVATE);
                String storedUsername = sharedPreferences.getString("username", "").toLowerCase(); // Normalize case
                String storedPasswordHash = sharedPreferences.getString("password_hash", "");

// Hash the entered password for comparison
                Object salt = null;
                String enteredPasswordHash = hashPassword(enteredPassword, salt); // Implement hashPassword()

// Compare credentials
                if (enteredUsername.equals(storedUsername) && enteredPasswordHash.equals(storedPasswordHash)) {
                    // Login successful

                } else {
                    // Invalid credentials
                    Log.e("LoginActivity", "Invalid credentials");
                    // Invalid credentials
                    Log.e("LoginActivity", "Stored username: " + storedUsername);
                    Log.e("LoginActivity", "Entered username: " + enteredUsername);
                    Log.e("LoginActivity", "Stored password hash: " + storedPasswordHash);
                    Log.e("LoginActivity", "Entered password hash: " + enteredPasswordHash);
                }

                // In LoginActivity, after successful login
                Intent mainIntent = new Intent(LoginActivity.this, MainActivity.class); // 'this' should be the LoginActivity context
// mainIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // Optional: If you want a new task
                startActivity(mainIntent);
// finish(); // Remove or adjust if it's causing issues
               /* if (isValidLogin(username, password)) {
                    Log.d("LoginActivity", "Starting MainActivity");
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish(); // Optional: Finish LoginActivity to prevent going back

                } else {
                    Toast.makeText(LoginActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }*/
            }

            private String hashPassword(String enteredPassword, Object salt) {
                return enteredPassword;
            }
        });
    }

}