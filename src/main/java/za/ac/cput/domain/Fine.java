package za.ac.cput.domain;

import java.time.LocalDate;

/**
 * Represents a fine issued when a member returns a book late.
 * Tracks PAYMENT STATUS, RELATED LOANS AND FINE AMOUNT
 */
public class Fine {
    public static final String STATUS_OUTSTANDING = "OUTSTANDING";
    public static final String STATUS_PAID = "PAID";
    public static final String STATUS_WAIVED = "WAIVED";

    private String fineId;
    private double amount;
    private String status;
    private LocalDate createdDate;
    private LocalDate paidDate;
    private Loan loan;

    /**
     * Creates a new outstanding fine for a loan.
     *
     * @param fineId unique identifier of the fine
     * @param loan   loan that the fine is issued for
     * @param amount fine amount; must not be negative
     * @throws IllegalArgumentException if the loan is null or the amount is
     *                                  negative
     */
    public Fine(String fineId, Loan loan, double amount) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Fine amount cannot be negative");
        }
        this.fineId = fineId;
        this.loan = loan;
        this.amount = amount;
        this.createdDate = LocalDate.now();
        this.status = STATUS_OUTSTANDING;
    }

    /**
     * Calculates the fine amount based on the related loan.
     *
     * @return calculated fine amount from the loan
     */
    public double calculateAmount() {
        return loan.calculateFine();
    }

    /**
     * Marks the fine as paid and records today's date as the payment date.
     */
    public void markAsPaid() {
        this.status = STATUS_PAID;
        this.paidDate = LocalDate.now();
        System.out.println("Fine marked as paid: " + fineId);
    }

    /**
     * Waives the fine so that the member no longer needs to pay it.
     */
    public void waiveFine() {
        this.status = STATUS_WAIVED;
        System.out.println("Fine waived: " + fineId);
    }

    /**
     * Checks whether the fine is still unpaid and not waived.
     *
     * @return true if the fine status is OUTSTANDING
     */
    public boolean isOutstanding() {
        return STATUS_OUTSTANDING.equals(status);
    }

    public String getFineId() {
        return fineId;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getPaidDate() {
        return paidDate;
    }

    public Loan getLoan() {
        return loan;
    }
}