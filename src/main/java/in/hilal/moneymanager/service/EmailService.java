package in.hilal.moneymanager.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor


public class EmailService {
    private final JavaMailSender mailSender;

    @Value(" ${spring.mail.properties.mail.smtp.from}")
    private String fromEmail;

    public void sendEmail(String to, String subject, String body) {

        try {
            SimpleMailMessage massage = new SimpleMailMessage();
            massage.setFrom(fromEmail);
            massage.setTo(to);
            massage.setSubject(subject);
            massage.setText(body);
            mailSender.send(massage);

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }
}
