package implementation;


import domain.Receiver;
import domain.Sender;
import service.SenderService;

import java.util.Scanner;

public class SafeNestImpl {
    public static void main(String[] args) {
        SenderService senderService = new SenderService();
        Sender sender = new Sender();
        Receiver receiver = new Receiver();

        System.out.println("Welcome to " + Sender.companyName);
        System.out.println(senderService.senderRegister(sender));
        System.out.println("Please Log in to your registered account ");
        String loginOutput=senderService.senderLogin(sender);
        System.out.println(loginOutput);
        if(loginOutput.contains("Invalid Credentials")) System.exit(0);
        System.out.println("Press 1 to display options and 0 to exit");
        int button = new Scanner(System.in).nextInt();
        while (button != 0 && button <= 1) {
            senderService.menu();
            int option = new Scanner(System.in).nextInt();
            switch (option) {
                case 1:{
                   senderService.raiseAlert(receiver); break;}
                case 2:{senderService.updateData(sender, receiver); break;}
                case 0: System.exit(0);
                default:{
                    System.out.println("Pressed the wrong button, try again"); break;}


            }
        }
    }
}