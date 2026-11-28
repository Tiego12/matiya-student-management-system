package za.co.studentmanagement.service;

import za.co.studentmanagement.model.Student;
import za.co.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.lang.NonNull;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Student> findAll(String search) {
        if (search == null || search.isBlank()) return repository.findAll();
        String term = search.trim();
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCourseContainingIgnoreCase(term, term, term, term);
    }
    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }
    public Student save(@NonNull Student student) {
        boolean duplicate = student.getId() == null
            ? repository.findByEmailIgnoreCase(student.getEmail()).isPresent()
            : repository.findByEmailIgnoreCaseAndIdNot(student.getEmail(), student.getId()).isPresent();
        if (duplicate) throw new IllegalStateException("A student with this email address already exists.");
        return repository.save(student);
    }
    public void delete(Long id) { repository.delete(findById(id)); }
    @Transactional(readOnly = true)
    public long countAll() { return repository.count(); }
    @Transactional(readOnly = true)
    public long countActive() { return repository.countByStatusIgnoreCase("Active"); }
}
