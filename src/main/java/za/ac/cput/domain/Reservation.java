package za.ac.cput.domain;

import java.time.LocalDate;

/**
 * Represents a book reservation made by a library member.
 * Stores reservation details, queue position, associated
 * member, book and current reservation status.
 */
public class Reservation {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_READY = "READY";
    public static final String STATUS_FULFILLED = "FULFILLED";

    private String reservationId;
    private LocalDate reservationDate;
    private String status;
    private int queuePosition;
    private Member member;
    private Book book;

    /**
     * Creates a reservation with the current date
     * and an initial status of PENDING.
     *
     * @param reservationId identifier of the reservation
     * @param member member associated with the reservation
     * @param book book being reserved
     * @param queuePosition assigned position in the reservation queue
     */
    public Reservation(String reservationId, Member member, Book book, int queuePosition) {
        this.reservationId = reservationId;
        this.member = member;
        this.book = book;
        this.reservationDate = LocalDate.now();
        this.status = STATUS_PENDING;
        this.queuePosition = queuePosition;
    }

    /**
     * Adds this reservation to the member's reservation list
     * if the book has no available copies.
     * If the book is available, no reservation is added.
     */
    public void placeReservation() {
        if (!book.checkAvailability()) {
            member.addReservation(this);
            System.out.println("Reservation placed. Queue position: " + queuePosition);
        } else {
            System.out.println("Book is available. No reservation needed.");
        }
    }

    /**
     * Changes the reservation status to CANCELLED
     * and prints a cancellation message.
     */
    public void cancelReservation() {
        this.status = STATUS_CANCELLED;
        System.out.println("Reservation cancelled: " + reservationId);
    }

    /**
     * Changes the reservation status to READY
     * and prints a message indicating readiness for pickup.
     */
    public void markAsReady() {
        this.status = STATUS_READY;
        System.out.println("Reservation is ready for pickup: " + reservationId);
    }

    /**
     * Changes the reservation status to FULFILLED
     * and prints a completion message.
     */
    public void markAsFulfilled() {
        this.status = STATUS_FULFILLED;
        System.out.println("Reservation fulfilled: " + reservationId);
    }

    public String getReservationId() {
        return reservationId; }

    public String getStatus() {
        return status; }

    public int getQueuePosition() {
        return queuePosition; }

    public Member getMember() {
        return member; }

    public Book getBook() {
        return book; }
}