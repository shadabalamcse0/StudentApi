package studentApi.StudentApi.service;

import studentApi.StudentApi.model.Student;
import studentApi.StudentApi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.getAllStudents();
    }

    public Student getStudentById(Long id) {
        return repo.getStudentById(id);
    }

    public void saveStudent(Student student) {
        repo.save(student);
    }

}