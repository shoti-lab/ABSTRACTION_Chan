package org.example.TuitionFeePayment;

import org.example.TuitionFeePayment.TuitionFeePayment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TuitionFeePaymentTest {

    // Arrange
    private TuitionFeePayment tuitionFeePayment;

    @BeforeEach
    void setup() {
        tuitionFeePayment = new TuitionFeePayment();
    }

    @Test
    @DisplayName("Calculate Tuition Fee")
    void shouldCalculateCorrectTuitionFee() {

        // Act
        double result = tuitionFeePayment.calculateTuitionFee(20, 500);

        // Assert
        assertEquals(10000, result);
    }

    @Test
    @DisplayName("Check Payment Balance")
    void shouldComputeCorrectBalance() {

        // Act
        tuitionFeePayment.calculateTuitionFee(20, 500);
        tuitionFeePayment.makePayment(8000);

        double balance = tuitionFeePayment.getBalance();

        // Assert
        assertEquals(2000, balance);
    }

    @Test
    @DisplayName("Check If Fully Paid")
    void shouldReturnTrueIfFullyPaid() {

        // Act
        tuitionFeePayment.calculateTuitionFee(20, 500);
        tuitionFeePayment.makePayment(10000);

        boolean status = tuitionFeePayment.isFullyPaid();

        // Assert
        assertTrue(status);
    }
}
