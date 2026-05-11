package com.example.intent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Spinner spCountry;
    RadioGroup rgGender;
    RadioButton selectedGender;
    CheckBox cbAgree;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        spCountry = findViewById(R.id.spCountry);
        rgGender = findViewById(R.id.rgGender);
        cbAgree = findViewById(R.id.cbAgree);
        btnSave = findViewById(R.id.btnSave);

        // Inisialisasi data Spinner agar tidak kosong
        String[] countries = {"Indonesia", "Malaysia", "Singapore"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, countries);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCountry.setAdapter(adapter);

        btnSave.setOnClickListener(v -> {
            int selectedId = rgGender.getCheckedRadioButtonId();
            selectedGender = findViewById(selectedId);

            // Validasi Sesuai PDF [cite: 253]
            if (selectedId == -1 || !cbAgree.isChecked()) {
                Toast.makeText(this, "all field must be filled", Toast.LENGTH_SHORT).show();
                return;
            } else {
                String selectedCountry = spCountry.getSelectedItem().toString();
                String gender = selectedGender.getText().toString();
                String cbStatus = "You have agreed to the terms and conditions.";

                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("country", selectedCountry);
                intent.putExtra("gender", gender);
                intent.putExtra("cbStatus", cbStatus);
                startActivity(intent);
            }
        });
    }
}