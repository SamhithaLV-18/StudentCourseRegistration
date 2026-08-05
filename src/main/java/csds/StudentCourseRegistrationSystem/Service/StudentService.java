package csds.StudentCourseRegistrationSystem.Service;

import csds.StudentCourseRegistrationSystem.Entity.Student;
import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student saveStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    void registerCourse(Long studentId, Long courseId);
}
