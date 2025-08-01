package in.sp.main.Client;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDto {
    private Long id;
    private String name;
    private String specialization;
    private String email;
    private String phone;
}