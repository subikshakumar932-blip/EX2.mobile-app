package com.example.ex1_60;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etUsername, etEmail, etPassword, etAge, etDob;
    RadioGroup rgGender;
    CheckBox cbAgree;
    Button btnLogin;
    LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etAge = findViewById(R.id.etAge);
        etDob = findViewById(R.id.etDob);
        rgGender = findViewById(R.id.rgGender);
        cbAgree = findViewById(R.id.cbAgree);
        btnLogin = findViewById(R.id.btnLogin);
        mainLayout = findViewById(R.id.mainLayout);

        // Disable keyboard for DOB
        etDob.setFocusable(false);
        etDob.setClickable(true);

        // Date Picker for DOB
        etDob.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    MainActivity.this,
                    (view, year, month, dayOfMonth) ->
                            etDob.setText(getString(
                                    R.string.dob_format,
                                    dayOfMonth,
                                    month + 1,
                                    year
                            )),
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );

            datePickerDialog.show();
        });

        // Login button click
        btnLogin.setOnClickListener(v -> {

            if (!cbAgree.isChecked()) {
                Toast.makeText(
                        MainActivity.this,
                        getString(R.string.agree_terms),
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            // Get values
            String username = etUsername.getText().toString();
            String email = etEmail.getText().toString();
            String age = etAge.getText().toString();
            String dob = etDob.getText().toString();

            int selectedGenderId = rgGender.getCheckedRadioButtonId();
            String gender = "Not selected";
            if (selectedGenderId != -1) {
                RadioButton rb = findViewById(selectedGenderId);
                gender = rb.getText().toString();
            }

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("username", username);
            intent.putExtra("email", email);
            intent.putExtra("age", age);
            intent.putExtra("dob", dob);
            intent.putExtra("gender", gender);

            startActivity(intent);
        });
    }
}