public class NotificationUtil {

    public static void sendEmail(String to, String subject, String body) {
        // Logic to send email
    }

    public static void sendSMS(String phoneNumber, String message) {
        // Logic to send SMS
    }

    public static void notifyNewBid(String userEmail, String productName, double bidAmount) {
        String subject = "New Bid on " + productName;
        String body = "You have placed a new bid of $" + bidAmount + " on " + productName + ".";
        sendEmail(userEmail, subject, body);
    }

    public static void notifyOutbid(String userEmail, String productName, double newBidAmount) {
        String subject = "Outbid Notification for " + productName;
        String body = "You have been outbid on " + productName + ". The new highest bid is $" + newBidAmount + ".";
        sendEmail(userEmail, subject, body);
    }

    public static void notifyAuctionResult(String winnerEmail, String productName, double finalBidAmount) {
        String subject = "Auction Result for " + productName;
        String body = "Congratulations! You have won the auction for " + productName + " with a bid of $" + finalBidAmount + ".";
        sendEmail(winnerEmail, subject, body);
    }
}