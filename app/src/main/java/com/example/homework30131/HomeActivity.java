package com.example.homework30131;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button btnHW1 = findViewById(R.id.btnHW1);
        Button btnHW2 = findViewById(R.id.btnHW2);

        btnHW1.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        btnHW2.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, EmployeeActivity.class);
            startActivity(intent);
        });
    }
}
