package za.co.studentmanagement.repository;

import za.co.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCourseContainingIgnoreCase(
        String firstName, String lastName, String email, String course);
    Optional<Student> findByEmailIgnoreCase(String email);
    Optional<Student> findByEmailIgnoreCaseAndIdNot(String email, Long id);
    long countByStatusIgnoreCase(String status);
}
