package com.example.healit;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    public Button btnFindTherapist, btnBookAppointment, btnCheckSymptoms, btnLogout;
    public TextView tvWelcomeUser, tvUpcomingAppointment;
    public Animation fadeIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome); // ✅ make sure this matches your XML filename

        // Initialize Views
        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        tvUpcomingAppointment = findViewById(R.id.tvUpcomingAppointment);

        btnFindTherapist = findViewById(R.id.btnFindTherapist);
        btnBookAppointment = findViewById(R.id.btnBookAppointment);
        btnCheckSymptoms = findViewById(R.id.btnCheckSymptoms);
        btnLogout = findViewById(R.id.btnLogout);

        // Load Animation
        fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);

        // ✅ Start animation only if the button is found
        if (btnFindTherapist != null) {
            btnFindTherapist.startAnimation(fadeIn);
        } else {
            Log.e("WelcomeActivity", "btnFindTherapist is null!");
        }

        if (btnBookAppointment != null) {
            btnBookAppointment.startAnimation(fadeIn);
        }

        if (btnCheckSymptoms != null) {
            btnCheckSymptoms.startAnimation(fadeIn);
        }

        if (btnLogout != null) {
            btnLogout.startAnimation(fadeIn);
        }
    }
}
