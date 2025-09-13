package com.example.healit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button btnAddLog, btnHistory, btnReminders, btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnAddLog = findViewById(R.id.btnAddLog);
        btnHistory = findViewById(R.id.btnHistory);
        btnReminders = findViewById(R.id.btnReminders);
        btnSettings = findViewById(R.id.btnSettings);

        // Example navigation (later we’ll create these activities)
        btnAddLog.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, AddLogActivity.class));
        });

        btnHistory.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, HistoryActivity.class));
        });

        btnReminders.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, RemindersActivity.class));
        });

        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, SettingsActivity.class));
        });
    }
}
