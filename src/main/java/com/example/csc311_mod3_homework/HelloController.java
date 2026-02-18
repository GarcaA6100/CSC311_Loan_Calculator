package com.example.csc311_mod3_homework;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.text.NumberFormat;

public class HelloController {

    // User types stuff in these
    @FXML private TextField txtAnnualRate;
    @FXML private TextField txtYears;
    @FXML private TextField txtLoanAmount;

    // We display results here (user can't edit these)
    @FXML private TextField txtMonthlyPayment;
    @FXML private TextField txtTotalPayment;

    @FXML
    protected void onComputePaymentClick() {
        try {
            // Grab what the user typed and turn it into numbers
            double annualRate = Double.parseDouble(txtAnnualRate.getText().trim());
            int years = Integer.parseInt(txtYears.getText().trim());
            double loanAmount = Double.parseDouble(txtLoanAmount.getText().trim());

            // Quick check so they don't type negative or zero
            if (annualRate < 0 || years <= 0 || loanAmount <= 0) {
                showError("Use positive numbers.\nYears and Loan Amount must be more than 0.");
                return;
            }

            // Convert annual percent to monthly decimal
            double monthlyRate = annualRate / 1200.0;

            // Total number of monthly payments
            int numberOfPayments = years * 12;

            double monthlyPayment;

            // If interest is 0%, just split it evenly
            if (monthlyRate == 0) {
                monthlyPayment = loanAmount / numberOfPayments;
            } else {
                // Normal loan payment formula
                monthlyPayment = loanAmount * monthlyRate /
                        (1 - Math.pow(1 + monthlyRate, -numberOfPayments));
            }

            // Total paid overall
            double totalPayment = monthlyPayment * numberOfPayments;

            // Format like money ($)
            NumberFormat money = NumberFormat.getCurrencyInstance();
            txtMonthlyPayment.setText(money.format(monthlyPayment));
            txtTotalPayment.setText(money.format(totalPayment));

        } catch (NumberFormatException e) {
            // This happens if they type letters or leave something blank
            showError("Please type numbers only.\nExample:\nRate: 4.5   Years: 4   Loan: 5000");
        }
    }

    // Pops up a simple error message box
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText("Something is wrong with the input");
        alert.setContentText(message);
        alert.showAndWait();
    }
}