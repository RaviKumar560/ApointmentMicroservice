package in.sp.main.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import in.sp.main.Client.DoctorClient;
import in.sp.main.Client.DoctorDto;
import in.sp.main.Client.NotificationClient;
import in.sp.main.Client.NotificationDto;
import in.sp.main.Client.UserClient;
import in.sp.main.Client.UserDto;
import in.sp.main.Entity.Appointment;
import in.sp.main.Repository.AppointmentRepository;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    @Autowired
    private UserClient userClient;
    @Autowired
    private DoctorClient doctorClient;
    @Autowired
    private NotificationClient notificationClient;
    
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;


    public Appointment createAppointment(Appointment appointment) {
        // Validate user*****
        UserDto user = userClient.getUserById(appointment.getUserId());
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // Validate doctor*********
        DoctorDto doctor = doctorClient.getDoctorById(appointment.getDoctorId());
        if (doctor == null) {
            throw new RuntimeException("Doctor not found");
        }

       //store name in db
        appointment.setUserName(user.getName());
        appointment.setDoctorName(doctor.getName());
        
        // Send Kafka Notification
        NotificationDto request = NotificationDto.builder()
                .recipient(user.getEmail())
                .subject("Appointment Confirmation")
                .message("Hi " + user.getName() + ", your appointment with Dr. " +
                         doctor.getName() + " on " + appointment.getAppointmentDate() + " is confirmed.")
                .build();

        try {
            String Message = objectMapper.writeValueAsString(request);
            kafkaTemplate.send("notification-topic",Message);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }


        return repository.save(appointment);
    }

    
  
    
    public List<Appointment> getAll() {
        return repository.findAll();
    }

    public Appointment getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
