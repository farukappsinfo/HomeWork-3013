package com.example.homework30131;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.time.LocalDate;

public class EmployeeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee);

        // Employee 1
        Employee employee1 = new Employee("Md Omar Faruk", "Software Engineer and Mobile App Developer", 50000, LocalDate.parse("2019-05-03"));
        TextView tvEmp1Name = findViewById(R.id.tvEmp1Name);
        TextView tvEmp1Position = findViewById(R.id.tvEmp1Position);
        TextView tvEmp1Salary = findViewById(R.id.tvEmp1Salary);
        TextView tvEmp1HireDate = findViewById(R.id.tvEmp1HireDate);
        TextView tvEmp1Years = findViewById(R.id.tvEmp1Years);

        tvEmp1Name.setText("Name: " + employee1.getName());
        tvEmp1Position.setText("Position: " + employee1.getPosition());
        tvEmp1Salary.setText("Salary: " + employee1.getSalary() + " USD");
        tvEmp1HireDate.setText("HireDate: " + employee1.getHireDate());
        tvEmp1Years.setText("Service Duration: " + employee1.getDurationOfService());

        // Employee 2
        Employee employee2 = new Employee("Md Sahin Alam", "Assistant Teacher Of Govt. Primary School", 20000, LocalDate.parse("2015-04-01"));
        TextView tvEmp2Name = findViewById(R.id.tvEmp2Name);
        TextView tvEmp2Position = findViewById(R.id.tvEmp2Position);
        TextView tvEmp2Salary = findViewById(R.id.tvEmp2Salary);
        TextView tvEmp2HireDate = findViewById(R.id.tvEmp2HireDate);
        TextView tvEmp2Years = findViewById(R.id.tvEmp2Years);

        tvEmp2Name.setText("Name: " + employee2.getName());
        tvEmp2Position.setText("Position: " + employee2.getPosition());
        tvEmp2Salary.setText("Salary: " + employee2.getSalary() + " USD");
        tvEmp2HireDate.setText("HireDate: " + employee2.getHireDate());
        tvEmp2Years.setText("Service Duration: " + employee2.getDurationOfService());

        // Employee 3
        Employee employee3 = new Employee("Md Abul Hasem Rabby", "Data Entry Operator", 15000, LocalDate.parse("2023-09-17"));
        TextView tvEmp3Name = findViewById(R.id.tvEmp3Name);
        TextView tvEmp3Position = findViewById(R.id.tvEmp3Position);
        TextView tvEmp3Salary = findViewById(R.id.tvEmp3Salary);
        TextView tvEmp3HireDate = findViewById(R.id.tvEmp3HireDate);
        TextView tvEmp3Years = findViewById(R.id.tvEmp3Years);

        tvEmp3Name.setText("Name: " + employee3.getName());
        tvEmp3Position.setText("Position: " + employee3.getPosition());
        tvEmp3Salary.setText("Salary: " + employee3.getSalary() + " USD");
        tvEmp3HireDate.setText("HireDate: " + employee3.getHireDate());
        tvEmp3Years.setText("Service Duration: " + employee3.getDurationOfService());

        // Navigation Buttons
        ImageButton btnHome = findViewById(R.id.btnHome);
        ImageButton btnBack = findViewById(R.id.btnBack);

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(EmployeeActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        btnBack.setOnClickListener(v -> {
            onBackPressed();
        });
    }
}
