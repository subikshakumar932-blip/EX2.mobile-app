package com.example.ex1_60;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView tvUsername, tvEmail, tvAge, tvDob, tvGender;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Initialize views
        tvUsername = findViewById(R.id.tvUsername);
        tvEmail = findViewById(R.id.tvEmail);
        tvAge = findViewById(R.id.tvAge);
        tvDob = findViewById(R.id.tvDob);
        tvGender = findViewById(R.id.tvGender);

        // Get data from intent
        String username = getIntent().getStringExtra("username");
        String email = getIntent().getStringExtra("email");
        String age = getIntent().getStringExtra("age");
        String dob = getIntent().getStringExtra("dob");
        String gender = getIntent().getStringExtra("gender");

        // Display data
        tvUsername.setText("Username: " + username);
        tvEmail.setText("Email: " + email);
        tvAge.setText("Age: " + age);
        tvDob.setText("DOB: " + dob);
        tvGender.setText("Gender: " + gender);
    }
}