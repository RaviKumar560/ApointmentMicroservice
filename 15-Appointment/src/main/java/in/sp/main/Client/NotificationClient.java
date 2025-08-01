package in.sp.main.Client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "NotificationService")
public interface NotificationClient {
    @PostMapping("/notifications")
    void sendNotification(@RequestBody NotificationDto request);
}