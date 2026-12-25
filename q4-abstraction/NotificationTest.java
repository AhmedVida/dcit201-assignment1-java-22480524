// Name: Ahmed Vida | Student ID: 22480524 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Your registration is confirmed. Please arrive early."));
        service.add(new SmsNotification("0201234567", "This SMS is deliberately longer than one hundred and sixty characters. " + "More text is added so the message costs two SMS units. " + "Please read all of the details carefully."));
        service.add(new EmailNotification("student@example.com", "Your results are available."));
        service.add(new PushNotification("tok_1234567890", "A new notice has been posted."));
        service.add(new EmailNotification("not-an-email", "This recipient is invalid."));
        double total = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", total);
        service.scheduleAll("2026-12-30 09:00");
    }
}
