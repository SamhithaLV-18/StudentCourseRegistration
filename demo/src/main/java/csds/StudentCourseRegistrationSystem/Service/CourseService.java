package csds.StudentCourseRegistrationSystem.Service;

import csds.StudentCourseRegistrationSystem.Entity.Course;
import java.util.List;

public interface CourseService {

    List<Course> getAllCourses();

    Course getCourseById(Long id);

    Course saveCourse(Course course);

    Course updateCourse(Long id, Course course);

    void deleteCourse(Long id);
}
