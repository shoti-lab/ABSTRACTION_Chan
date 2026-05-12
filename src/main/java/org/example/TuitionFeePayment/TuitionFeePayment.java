package org.example.TuitionFeePayment;

public class TuitionFeePayment {

    private double totalTuitionFee;
    private double balance;

    public double calculateTuitionFee(int units, double feePerUnit) {
        totalTuitionFee = units * feePerUnit;
        return totalTuitionFee;
    }

    public void makePayment(double amount) {
        balance = totalTuitionFee - amount;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isFullyPaid() {
        return balance <= 0;
    }
}