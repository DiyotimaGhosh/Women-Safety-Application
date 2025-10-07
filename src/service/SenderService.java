package service;

import domain.Receiver;
import domain.Sender;

import java.awt.*;
import java.net.URI;
import java.util.Date;
import java.util.Scanner;

public class SenderService implements ISenderService{
    Sender sender= new Sender();
    Scanner sc= new Scanner(System.in);
    @Override
    public String senderRegister(Sender sender) {
        System.out.println("Enter Your Name ");
        sender.setSenderName(sc.nextLine());
        System.out.println("Enter Your Email ");
        sender.setSenderEmail(sc.nextLine());
        System.out.println("Enter Your Phone Number ");
        sender.setSenderPhoneNumber(sc.nextLong());
        sc.nextLine();
        System.out.println("Enter Your Password ");
        sender.setSenderPassword(sc.nextLine());
        System.out.println("Enter receiver name");
        new Receiver().setReceiverName(sc.nextLine());
        System.out.println("Enter relationship with the receiver");
        String relationship= new Scanner(System.in).nextLine();
        System.out.println("Enter receiver Email");
        new Receiver().setReceiverEmail(sc.nextLine());
        return ("You have successfully registered to "+Sender.companyName+ " on "+ new Date());
    }

    @Override
    public String senderLogin(Sender sender) {

        System.out.println("Enter your registered Email");
        String email=sc.nextLine();
        System.out.println("Enter your registered Password");
        String password= sc.nextLine();
        try {
            if (!sender.getSenderEmail().equals(email)) {
                throw new Exception("Invalid Credentials");
                }
            if(!sender.getSenderPassword().equals(password)){
                throw new Exception("Invalid Credentials");
            }
            else return "You have successfully logged-in to your "+Sender.companyName+" account on "+new Date();

        }
        catch (Exception e){
         return e.getMessage();
        }
    }

    @Override
    public void raiseAlert(Receiver receiver) {
        System.out.println("We are generating an alert message");
        try {
            String to = receiver.getReceiverEmail();
            String subject = "Danger Alert";
            String body = "Alert: In Danger!! Help";

            String uriStr = String.format("mailto:%s?subject=%s&body=%s",
                    to,
                    subject.replace(" ", "%20"),
                    body.replace(" ", "%20"));

            Desktop.getDesktop().mail(new URI(uriStr));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void updateData(Sender sender, Receiver receiver) {
        System.out.println("Press 1 to to update Sender Name, 2 for Sender Email, 3 for Sender Password, 4 for Sender Phone Number" +
                "5 for Receiver Email and 6 for Receiver Name");
        int button= sc.nextInt();
        sc.nextLine();
        switch (button){
            case 1:{
                String name= sender.getSenderName();
                System.out.println("Enter the updated Sender Name");
                sender.setSenderName(sc.nextLine());
                System.out.println("Sender name has been updated from"+name+" to "+ sender.getSenderName());
            break;}
            case 2:{
                String email= sender.getSenderEmail();
                System.out.println("Enter the updated Sender Email");
                sender.setSenderEmail(sc.nextLine());
                System.out.println("Sender email has been updated from "+email+" to "+ sender.getSenderEmail());
           break; }
            case 3: {
                String password= sender.getSenderPassword();
                System.out.println("Enter the updated Sender Password");
                sender.setSenderPassword(sc.nextLine());
                System.out.println("Sender Password has been updated from "+password+" to "+ sender.getSenderPassword());
            break;}
            case 4: {
                long phoneNumber= sender.getSenderPhoneNumber();
                System.out.println("Enter the updated Sender Name");
                sender.setSenderPhoneNumber(sc.nextLong());
                System.out.println("Sender phone number has been updated from "+phoneNumber+" to "+ sender.getSenderEmail());
            break;}
            case 5: {
                String email= receiver.getReceiverEmail();
                System.out.println("Enter the updated Receiver Email");
                receiver.setReceiverEmail(sc.nextLine());
                System.out.println("Receiver Email has been updated from "+email+" to "+ receiver.getReceiverEmail());
            break;}
            case 6: {
                String name= receiver.getReceiverName();
                System.out.println("Enter the updated Receiver Name");
                receiver.setReceiverName(sc.nextLine());
                System.out.println("Receiver name has been updated from "+name+" to "+ receiver.getReceiverName());
           break; }

        }

    }

    @Override
    public void menu() {
        System.out.println("Press 1 to Send Danger Alert and 2 to Update data and 0 to exit ");
    }
}
