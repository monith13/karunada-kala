package com.example.karunadakala;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WorkshopActivity extends AppCompatActivity {

    EditText etName, etPhone, etArt;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workshop);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etArt = findViewById(R.id.etArt);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            Toast.makeText(
                    WorkshopActivity.this,
                    "Registration Successful!",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}