package in.sp.main.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.Entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
