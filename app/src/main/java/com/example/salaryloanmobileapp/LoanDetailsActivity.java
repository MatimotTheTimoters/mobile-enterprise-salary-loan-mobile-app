package com.example.salaryloanmobileapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.salaryloanmobileapp.User;

public class LoanDetailsActivity extends AppCompatActivity {
    TextView tvLoanAmount, tvInterest, tvTakeHomeLoan, tvServiceCharge, tvMonthlyAmortization;
    User registeredUser;
    double monthlySalary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_loan_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        registeredUser = (User) getIntent().getSerializableExtra("newUser");
        monthlySalary = registeredUser.getMonthlySalary();
    }

    public void assignIDs() {
        tvLoanAmount = (TextView) findViewById(R.id.tvLoanAmountValue);
        tvInterest = (TextView) findViewById(R.id.tvInterestValue);
        tvTakeHomeLoan = (TextView) findViewById(R.id.tvHomeLoanValue);
        tvServiceCharge = (TextView) findViewById(R.id.tvServiceChargeValue);
        tvMonthlyAmortization = (TextView) findViewById(R.id.tvMonthlyAmortizationValue);
    }

    public void calculateLoan() {

    }

    public void displayOutput() {

    }
}