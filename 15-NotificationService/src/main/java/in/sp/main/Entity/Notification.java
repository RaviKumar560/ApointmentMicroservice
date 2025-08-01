package in.sp.main.Entity;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    private String recipient;
    private String subject;
    private String message;
}