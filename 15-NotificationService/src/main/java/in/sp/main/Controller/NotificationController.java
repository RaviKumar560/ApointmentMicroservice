package in.sp.main.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import in.sp.main.Entity.Notification;
import in.sp.main.Service.EmailService;


@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private EmailService emailService;

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody Notification request) {
    	emailService.sendEmail(request);
        return ResponseEntity.ok("Notification sent successfully.");
    }
}