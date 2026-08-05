package csds.StudentCourseRegistrationSystem.Service;

import csds.StudentCourseRegistrationSystem.Entity.Course;
import csds.StudentCourseRegistrationSystem.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Long id, Course course) {

        Course existing = courseRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setCourseName(course.getCourseName());
            existing.setCourseCode(course.getCourseCode());
            existing.setCredits(course.getCredits());

            return courseRepository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
