package com.example.salaryloanmobileapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.salaryloanmobileapp.User;

public class LoanDetailsActivity extends AppCompatActivity {
    TextView tvCurrentUser, tvLoanAmount, tvInterest, tvTakeHomeLoan, tvServiceCharge, tvMonthlyAmortization;
    EditText etMonthsToPay;
    Button btnCalculateLoan;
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

        assignIDs();

        registeredUser = (User) getIntent().getSerializableExtra("registeredUser");
        double monthlySalary = registeredUser.getMonthlySalary();

        String fullName = String.format("%1s %2s",registeredUser.getFirstName(), registeredUser.getLastName());
        tvCurrentUser.setText(fullName);
    }

    public void assignIDs() {
        tvCurrentUser = (TextView) findViewById(R.id.tvCurrentUserValue);
        tvLoanAmount = (TextView) findViewById(R.id.tvLoanAmountValue);
        tvInterest = (TextView) findViewById(R.id.tvInterestValue);
        tvTakeHomeLoan = (TextView) findViewById(R.id.tvHomeLoanValue);
        tvServiceCharge = (TextView) findViewById(R.id.tvServiceChargeValue);
        tvMonthlyAmortization = (TextView) findViewById(R.id.tvMonthlyAmortizationValue);

        etMonthsToPay = (EditText) findViewById(R.id.etMonthsToPay);
        btnCalculateLoanOnClick(R.id.btnCalculate);
    }

    public void btnCalculateLoanOnClick(int id) {
        btnCalculateLoan = (Button) findViewById(id);
        btnCalculateLoan.setOnClickListener(view -> {
            calculateLoan();
        });
    }

    public double calculateInterestRate(int monthsToPay) {
        if (monthsToPay < 1 || monthsToPay > 25) {
            Toast.makeText(getApplicationContext(), "Months to pay cannot be below 1 or greater than 25.", Toast.LENGTH_SHORT).show();
            return -1;
        }

        return (monthsToPay >= 1 || monthsToPay <= 5) ? 0.62 :
               (monthsToPay >= 6 || monthsToPay <= 10) ? 0.65 :
               (monthsToPay >= 11 || monthsToPay <= 15) ? 0.68 :
               (monthsToPay >= 16 || monthsToPay <= 20) ? 0.75 : 0.80;
    }

    public void calculateLoan() {
        double loanAmount = monthlySalary * 2.5;
        int monthsToPay = Integer.parseInt(String.valueOf(etMonthsToPay.getText()));
        double interestRate = calculateInterestRate(monthsToPay);

        if (interestRate == -1) {
            return;
        }

        double interest = loanAmount * monthsToPay * interestRate;
        double serviceCharge = loanAmount * 0.2;
        double homeLoan = loanAmount - (interest + serviceCharge);
        double monthlyAmortization = loanAmount / monthsToPay;

        displayOutput(loanAmount, interest, serviceCharge, homeLoan, monthlyAmortization);
    }

    public void displayOutput(double loanAmount, double interest, double serviceCharge, double homeLoan, double monthlyAmortization) {
        tvLoanAmount.setText(String.format("%.2f",loanAmount));
        tvInterest.setText(String.format("%.2f",interest));
        tvServiceCharge.setText(String.format("%.2f",serviceCharge));
        tvTakeHomeLoan.setText(String.format("%.2f",homeLoan));
        tvMonthlyAmortization.setText(String.format("%.2f",monthlyAmortization));
    }
}