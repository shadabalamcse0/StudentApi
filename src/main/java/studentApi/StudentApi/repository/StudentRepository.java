package studentApi.StudentApi.repository;

import org.springframework.data.jpa.repository.Query;
import studentApi.StudentApi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Call stored procedure to fetch all students
    @Query(value = "CALL get_all_students()", nativeQuery = true)
    List<Student> getAllStudents();

    // Call stored procedure to fetch a single student
    @Query(value = "CALL get_student_by_id(:studentId)", nativeQuery = true)
    Student getStudentById(Long studentId);

    // Call stored procedure to insert a student
    @Query(value = "CALL insert_student(:s_name, :s_email, :s_age)", nativeQuery = true)
    void insertStudent(String s_name, String s_email, int s_age);
}
