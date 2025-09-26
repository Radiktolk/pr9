package z3;

public class Smartphone extends MobilePhone{

    public Smartphone(String number) {
        super(number);
    }

    public void sendEmail(String messageText, String email) {
        System.out.println("Напишем другу сообщение " + messageText + " по email " + email);
    }
}