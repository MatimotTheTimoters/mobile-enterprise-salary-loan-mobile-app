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

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    ArrayList<User> users;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        assignIDs();
        users = (ArrayList<User>) getIntent().getSerializableExtra("users");
    }

    public void assignIDs() {
        etEmail = (EditText) findViewById(R.id.etEmail);
        etPassword = (EditText) findViewById(R.id.etPassword);

        btnLoginOnClick(R.id.btnLogin);
    }

    public void btnLoginOnClick(int id) {
        btnLogin = (Button) findViewById(id);
        btnLogin.setOnClickListener(view -> {
            User registeredUser = findUser(users);
            boolean userFound = registeredUser != null;

            if (userFound) {
                // Start intent
                Intent intent = new Intent(LoginActivity.this, LoanDetailsActivity.class);
                intent.putExtra("registeredUser", registeredUser);
                startActivity(intent);
            } else {
                Toast.makeText(getApplicationContext(), "Invalid login credentials.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public User findUser(ArrayList<User> users) {
        for (User user: users) {
            String email = user.getEmail();
            String password = user.getPassword();

            if (email.equals(String.valueOf(etEmail.getText())) &&
                    password.equals(String.valueOf(etPassword.getText()))
            ) {
                return user;
            }
        }

        return null;
    }
}