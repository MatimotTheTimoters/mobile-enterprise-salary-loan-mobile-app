package com.example.salaryloanmobileapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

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
            // Start intent
        });
    }
}