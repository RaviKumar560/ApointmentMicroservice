package in.sp.main.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import in.sp.main.Entity.Notification;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;
    

    @Autowired
    private ObjectMapper objectMapper;

    public void sendEmail(Notification request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(request.getRecipient());
        message.setSubject(request.getSubject());
        message.setText(request.getMessage());
        message.setFrom("codecraftprogram@gmail.com");

        mailSender.send(message);
        System.out.println("Email sent to " + request.getRecipient());
    }
    
    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void listen(String message) {
        try {
            Notification request = objectMapper.readValue(message, Notification.class);
            if (request.getRecipient().contains("@")) {
                sendEmail(request);
            }
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

}