package csds.StudentCourseRegistrationSystem.Controller;

import csds.StudentCourseRegistrationSystem.Entity.Course;
import csds.StudentCourseRegistrationSystem.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Display all courses
    @GetMapping("/courses")
    public String viewCourses(Model model) {

        model.addAttribute("courses",
                courseService.getAllCourses());

        return "courses";
    }

    // Show add course form
    @GetMapping("/courses/new")
    public String showCourseForm(Model model) {

        model.addAttribute("course", new Course());

        return "course-form";
    }

    // Save course
    @PostMapping("/courses/save")
    public String saveCourse(@ModelAttribute Course course) {

        courseService.saveCourse(course);

        return "redirect:/courses";
    }

    // Show edit form
    @GetMapping("/courses/edit/{id}")
    public String editCourse(@PathVariable Long id,
                             Model model) {

        model.addAttribute("course",
                courseService.getCourseById(id));

        return "course-form";
    }

    // Update course
    @PostMapping("/courses/update/{id}")
    public String updateCourse(@PathVariable Long id,
                               @ModelAttribute Course course) {

        courseService.updateCourse(id, course);

        return "redirect:/courses";
    }

    // Delete course
    @GetMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {

        courseService.deleteCourse(id);

        return "redirect:/courses";
    }
}
