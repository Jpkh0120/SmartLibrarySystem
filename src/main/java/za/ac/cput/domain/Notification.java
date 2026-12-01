package za.ac.cput.domain;

import java.time.LocalDate;

/**
 * Represents a notification that sent to library member
 * Track message, type and lifecycle status of the notification from genera
 * Notification
 */
public class Notification {
    public static final String STATUS_GENERATED = "GENERATED";
    public static final String STATUS_DELIVERED = "DELIVERED";
    public static final String STATUS_READ = "READ";
    public static final String STATUS_DISMISSED = "DISMISSED";
    public static final String STATUS_ARCHIVED = "ARCHIVED";

    private String notificationId;
    private String message;
    private String type;
    private String status;
    private LocalDate createdDate;
    private Member member;

    /**
     * Creates a new notification with the status GENERATED.
     *
     * @param notificationId unique identifier of the notification
     * @param message        content of the notification
     * @param type           category of the notification (for example, overdue or
     *                       reminder)
     * @param member         member who receives the notification
     */
    public Notification(String notificationId, String message, String type, Member member) {
        this.notificationId = notificationId;
        this.message = message;
        this.type = type;
        this.member = member;
        this.createdDate = LocalDate.now();
        this.status = "GENERATED";
    }

    /**
     * Sets the status to GENERATED and prints the notification message.
     */
    public void generate() {
        this.status = STATUS_GENERATED;
        System.out.println("Notification generated: " + message);
    }

    /**
     * Sets the status to DELIVERED and prints the name of the receiving member.
     * If no member is assigned, a message is printed instead.
     */
    public void deliver() {
        this.status = STATUS_DELIVERED;
        if (member == null) {
            System.out.println("Notification delivered but no member assigned");
            return;
        }
        System.out.println("Notification delivered to: " + member.getFullName());
    }

    /**
     * Marks the notification as read by the member.
     */
    public void markAsRead() {
        this.status = STATUS_READ;
        System.out.println("Notification marked as read.");
    }

    /**
     * Dismisses the notification so it is no longer shown as active.
     */
    public void dismiss() {
        this.status = STATUS_DISMISSED;
        System.out.println("Notification dismissed.");
    }

    /**
     * Archives the notification for record keeping.
     */
    public void archive() {
        this.status = STATUS_ARCHIVED;
        System.out.println("Notification archived.");
    }

    public String getNotificationId() {
        return notificationId;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getCreatedDaate() {
        return createdDate;
    }
}