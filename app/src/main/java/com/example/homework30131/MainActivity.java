package com.example.homework30131;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Rectangle
        TextView tvRectangleArea = findViewById(R.id.tvRectangleArea);
        TextView tvRectanglePerimeter = findViewById(R.id.tvRectanglePerimeter);
        Shape rectangle = new Rectangle(10, 12);
        tvRectangleArea.setText("Area: " + rectangle.getArea());
        tvRectanglePerimeter.setText("Perimeter: " + rectangle.getPerimeter());

        // Circle
        TextView tvCircleArea = findViewById(R.id.tvCircleArea);
        TextView tvCirclePerimeter = findViewById(R.id.tvCirclePerimeter);
        Shape circle = new Circle(5);
        tvCircleArea.setText("Area: " + circle.getArea());
        tvCirclePerimeter.setText("Perimeter: " + circle.getPerimeter());

        // Triangle
        TextView tvTriangleArea = findViewById(R.id.tvTriangleArea);
        TextView tvTrianglePerimeter = findViewById(R.id.tvTrianglePerimeter);
        Shape triangle = new Triangle(7, 8, 6);
        tvTriangleArea.setText("Area: " + triangle.getArea());
        tvTrianglePerimeter.setText("Perimeter: " + triangle.getPerimeter());

        // Navigation Buttons
        ImageButton btnHome = findViewById(R.id.btnHome);
        ImageButton btnBack = findViewById(R.id.btnBack);

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        btnBack.setOnClickListener(v -> {
            onBackPressed();
        });
    }
}
