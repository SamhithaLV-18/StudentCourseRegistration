package csds.StudentCourseRegistrationSystem.Controller;

import csds.StudentCourseRegistrationSystem.Entity.Course;
import csds.StudentCourseRegistrationSystem.Entity.Student;
import csds.StudentCourseRegistrationSystem.Service.CourseService;
import csds.StudentCourseRegistrationSystem.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    // Display all students
    @GetMapping("/students")
    public String viewStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }

    // Show add student form
    @GetMapping("/students/new")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    // Save student
    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    // Show edit student form
    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "student-form";
    }

    // Update student
    @PostMapping("/students/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute Student student) {
        studentService.updateStudent(id, student);
        return "redirect:/students";
    }

    // Delete student
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }

    // Show course registration page
    @GetMapping("/students/register/{id}")
    public String registerCoursePage(@PathVariable Long id, Model model) {

        model.addAttribute("student",
                studentService.getStudentById(id));

        model.addAttribute("courses",
                courseService.getAllCourses());

        return "register-course";
    }

    // Register course
    @PostMapping("/students/register")
    public String registerCourse(@RequestParam Long studentId,
                                 @RequestParam Long courseId) {

        studentService.registerCourse(studentId, courseId);

        return "redirect:/students";
    }
}