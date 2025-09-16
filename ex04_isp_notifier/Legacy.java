interface SmsNotifier {
    void sendSms(String phone, String text);
}

interface Emailnotifier {
    void sendEmail(String to, String subject, String body);
}

interface PushNotifier {
    void sendPush(String deviceToken, String msg);
}

class PushOnlyNotifier implements PushNotifier{
    public void sendPush(String deviceToken, String msg) {
        System.out.println("Sending Push, your device token is: " + deviceToken + " - " + msg);
    }
}

class EmailOnlyNotifier implements Emailnotifier {

    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("Sending Email to " + to + " - Subject: " + subject + "\n " + body);
    }
}

class SmsOnlyNotifier implements SmsNotifier {
    @Override
    public void sendSms(String phone, String text) {
        System.out.println("Sending SMS to " + phone + ": " + text);
    }
}

class Main4 {
    public static void main(String[] args) {
        Emailnotifier emailnotifier = new EmailOnlyNotifier();
        PushNotifier pushNotifier = new PushOnlyNotifier();
        SmsNotifier smsNotifier = new SmsOnlyNotifier();

        emailnotifier.sendEmail("Raquel", "BOM DIA ISABELI", "Passando para te desejar um bom dia!");
        pushNotifier.sendPush("1547890", "Parabéns você ganhou uma promoção de natal!");
        smsNotifier.sendSms("47997028529", "Olá, tudo bem?");
    }
}