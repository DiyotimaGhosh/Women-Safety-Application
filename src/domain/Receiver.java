package domain;

public class Receiver {

    private String receiverName;
    private String receiverEmail;

    public Receiver() {
    }

    public Receiver(String receiverEmail, String receiverName) {
        this.receiverEmail = receiverEmail;
        this.receiverName = receiverName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public void setReceiverEmail(String receiverEmail) {
        this.receiverEmail = receiverEmail;
    }
}
