package com.example.intent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    TextView tvCountry, tvGender, tvAgreement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.result_layout);

        tvCountry = findViewById(R.id.tvCountry);
        tvGender = findViewById(R.id.tvGender);
        tvAgreement = findViewById(R.id.tvAgreement);

        Intent intent = getIntent();
        String country = intent.getStringExtra("country");
        String gender = intent.getStringExtra("gender");
        String cbStatus = intent.getStringExtra("cbStatus");

        tvCountry.setText("Selected Country: " + country);
        tvGender.setText("Selected Gender: " + gender);
        tvAgreement.setText(cbStatus);
    }
}