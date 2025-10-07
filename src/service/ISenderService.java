package service;

import domain.Receiver;
import domain.Sender;

public interface ISenderService {

    public String senderRegister(Sender sender);
    public String senderLogin(Sender sender);
    public void raiseAlert(Receiver receiver);
    public void updateData(Sender sender, Receiver receiver);
    public void menu();
}
