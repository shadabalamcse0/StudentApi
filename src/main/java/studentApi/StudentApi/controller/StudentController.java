package studentApi.StudentApi.controller;

import studentApi.StudentApi.model.Student;
import studentApi.StudentApi.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PostMapping
    public String create(@RequestBody Student student) {
        service.saveStudent(student);
        return "Student saved successfully!";
    }
}