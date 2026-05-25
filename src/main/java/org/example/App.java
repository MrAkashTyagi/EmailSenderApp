package org.example;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.io.File;
import java.util.Properties;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        System.out.println("Preparing to send message ...");
        String message = "Hello, Dear, This is a message for security check..";
        String subject = "Learning Java Mail: Akash";
        String to = "toEmail";
        String from = "yourEmail";

        //        sendEmail(message, subject, to, from);

//    this method is responsible for sending message with attachment

        sendAttach(message, subject, to, from);

    }

    private static void sendAttach(String message, String subject, String to, String from) {

        //        variable for gamil host
        String host = "smtp.gmail.com";

//        get the system properties
        Properties properties = System.getProperties();
        System.out.println("Properties : " + properties);
//        setting important information to properties object

//        set host
        properties.put("mail.smtp.host", host);

//        set port
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

//        Step 1:

//        get the session object

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("test@gmail.com", "******");
            }
        });

        session.setDebug(true);

//        Step 2:
//        compose the message

        MimeMessage m = new MimeMessage(session);

        try {
//            from email
            m.setFrom(from);

//            set recipient
            m.addRecipients(Message.RecipientType.TO, String.valueOf(new InternetAddress(to)));

//            adding subject to message
            m.setSubject(subject);


//            attachment...
//file path
            String path = "C:\\Users\\hp\\Downloads\\bg.jpg";


            MimeMultipart mimeMultipart = new MimeMultipart();
//text
//file

            MimeBodyPart textMime = new MimeBodyPart();

            MimeBodyPart fileMime = new MimeBodyPart();


            try {

                textMime.setText(message);

                File file = new File(path);
                fileMime.attachFile(file);


                mimeMultipart.addBodyPart(textMime);
                mimeMultipart.addBodyPart(fileMime);

                m.setContent(mimeMultipart);

            } catch (Exception e) {
                e.printStackTrace();
            }


//              Step: 3 send the message using transport class

            Transport.send(m);

            System.out.println("Send successfully ................");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //    this method is responsible to send email
    private static void sendEmail(String message, String subject, String to, String from) {

//        variable for gamil host
        String host = "smtp.gmail.com";

//        get the system properties
        Properties properties = System.getProperties();
        System.out.println("Properties : " + properties);
//        setting important information to properties object

//        set host
        properties.put("mail.smtp.host", host);

//        set port
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

//        Step 1:

//        get the session object

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("youremail", "your password");
            }
        });

        session.setDebug(true);

//        Step 2:
//        compose the message

        MimeMessage m = new MimeMessage(session);

        try {
//            from email
            m.setFrom(from);

//            set recipient
            m.addRecipients(Message.RecipientType.TO, String.valueOf(new InternetAddress(to)));

//            adding subject to message
            m.setSubject(subject);

//            adding text to message
            m.setText(message);

//            Step: 3 send the message using transport class

            Transport.send(m);

            System.out.println("Send successfully ................");

        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
