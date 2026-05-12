import org.example.TuitionFeePayment.TuitionFeePayment;

public class Main {

    public static void main(String[] args) {

        TuitionFeePayment payment = new TuitionFeePayment();

        // calculate tuition fee
        double total = payment.calculateTuitionFee(20, 500);

        // make payment
        payment.makePayment(8000);

        // display results
        System.out.println("Total Tuition Fee: " + total);
        System.out.println("Remaining Balance: " + payment.getBalance());

        if (payment.isFullyPaid()) {
            System.out.println("Status: Fully Paid");
        } else {
            System.out.println("Status: Not Fully Paid");
        }

    }
}
