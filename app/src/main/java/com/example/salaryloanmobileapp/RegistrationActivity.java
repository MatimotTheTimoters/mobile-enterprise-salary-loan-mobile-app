package com.example.salaryloanmobileapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.salaryloanmobileapp.User;

import java.util.ArrayList;

public class RegistrationActivity extends AppCompatActivity {
    // Variables
    EditText etFirstName, etLastName, etBasicSalary, etEmail, etPassword, etConfirmPassword;
    Button btnRegister;
    ArrayList<User> users = new ArrayList<User>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        assignIDs();
    }

    // Methods
    public void assignIDs() {
        etFirstName = (EditText) findViewById(R.id.etFirstName);
        etLastName = (EditText) findViewById(R.id.etLastName);
        etBasicSalary = (EditText) findViewById(R.id.etBasicSalary);
        etEmail = (EditText) findViewById(R.id.etEmail);
        etPassword = (EditText) findViewById(R.id.etPassword);
        etConfirmPassword = (EditText) findViewById(R.id.etConfirmPassword);

        btnRegisterOnClick(R.id.btnRegister);
    }

    public void btnRegisterOnClick(int id) {
        btnRegister = (Button) findViewById(id);
        btnRegister.setOnClickListener(view -> {
            boolean userAdded = addUser();

            // Start intent
            if (userAdded) {
                Intent intent = new Intent(RegistrationActivity.this, LoginActivity.class);
                intent.putExtra("users", users);
                startActivity(intent);
            }
        });
    }

    public Boolean addUser() {
        // Get input
        String firstName = etFirstName.getText().toString();
        String lastName = etLastName.getText().toString();
        double basicSalary = Double.parseDouble(etBasicSalary.getText().toString());
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        // Check if input empty
        if (firstName.isEmpty() || lastName.isEmpty() ||
                basicSalary == 0.0 || email.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(getApplicationContext(), "Input is missing or invalid", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Check if passwords match
        if (password.equals(confirmPassword)) {
            User newUser = new User(firstName, lastName, email, password, basicSalary);
            users.add(newUser);
        }
        else {
            Toast.makeText(getApplicationContext(), "Passwords don't match.", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }
}