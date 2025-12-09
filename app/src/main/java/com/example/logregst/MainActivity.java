package com.example.logregst;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private Button btnLogout;
    private DatabaseHelper dbHelper;
    private SharedPreferences sharedPreferences;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);

        // Ambil username dari SharedPreferences
        currentUsername = sharedPreferences.getString("username", "");

        if (currentUsername.isEmpty()) {
            logout();
            return;
        }

        // Ambil data user
        User user = dbHelper.getUserData(currentUsername);
        if (user != null) {
            tvWelcome.setText("Selamat datang, " + user.getFullName() +
                    "\nUsername: " + user.getUsername() +
                    "\nEmail: " + user.getEmail());
        }

        btnLogout.setOnClickListener(v -> logout());
    }

    private void logout() {
        // Hapus session
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Toast.makeText(this, "Logout berhasil!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}