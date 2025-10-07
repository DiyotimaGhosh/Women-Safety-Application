package domain;


public class Sender {
    private String senderName;
    private String senderEmail;
    private long senderPhoneNumber;
    private String senderPassword;
    public static final String companyName= "Safe Nest";

    public Sender() {
    }

    public Sender(String senderName, String senderEmail, long senderPhoneNumber, String senderPassword) {
        this.senderName = senderName;
        this.senderEmail = senderEmail;
        this.senderPhoneNumber = senderPhoneNumber;
        this.senderPassword = senderPassword;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }

    public long getSenderPhoneNumber() {
        return senderPhoneNumber;
    }

    public void setSenderPhoneNumber(long senderPhoneNumber) {
        this.senderPhoneNumber = senderPhoneNumber;
    }

    public String getSenderPassword() {
        return senderPassword;
    }

    public void setSenderPassword(String senderPassword) {
        this.senderPassword = senderPassword;
    }
}
