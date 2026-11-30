
package ie.dbs.advancedwebdemo1.course;

import ie.dbs.advancedwebdemo1.trainer.Trainer;
import ie.dbs.advancedwebdemo1.trainer.TrainerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final TrainerRepository trainerRepository;

    public CourseService(
            CourseRepository courseRepository,
            TrainerRepository trainerRepository) {

        this.courseRepository = courseRepository;
        this.trainerRepository = trainerRepository;
    }

    @Transactional(readOnly = true)
    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Transactional
    public Course createCourse(CourseForm form) {

        Trainer trainer = trainerRepository
                .findById(form.getTrainerId()).orElse(null);

        if (trainer == null) return null;

        Course course = new Course(
                form.getName(),
                form.getCapacity(),
                trainer
        );

        return courseRepository.save(course);
    }

    @Transactional
    public Course updateCourse(Long id, CourseForm form) {

        Course course = courseRepository
                .findById(id).orElse(null);

        if (course == null) return null;

        Trainer trainer = trainerRepository
                .findById(form.getTrainerId()).orElse(null);

        if (trainer == null) return null;

        course.setName(form.getName());
        course.setCapacity(form.getCapacity());
        course.setTrainer(trainer);

        return courseRepository.save(course);
    }

    @Transactional
    public boolean deleteCourse(Long id) {

        if (!courseRepository.existsById(id)) {
            return false;
        }

        courseRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    public List<Course> searchCourses(String name) {
        return courseRepository
                .findByNameContainingIgnoreCase(name);
    }

    // WEEK 7 REST API METHODS

    @Transactional(readOnly = true)
    public List<CourseApiResponse> getCourseApiList() {

        List<Course> courses = courseRepository.findAll();
        List<CourseApiResponse> responses = new ArrayList<>();

        for (Course course : courses) {
            responses.add(toApiResponse(course));
        }

        return responses;
    }

    @Transactional(readOnly = true)
    public CourseApiResponse getCourseApiById(Long id) {

        Course course = courseRepository
                .findById(id).orElse(null);

        if (course == null) return null;

        return toApiResponse(course);
    }

    @Transactional
    public CourseApiResponse createCourseApi(
            CourseApiRequest request) {

        Trainer trainer = trainerRepository
                .findById(request.getTrainerId())
                .orElse(null);

        if (trainer == null) return null;

        Course course = new Course(
                request.getName(),
                request.getCapacity(),
                trainer
        );

        Course savedCourse = courseRepository.save(course);

        return toApiResponse(savedCourse);
    }

    @Transactional
    public CourseApiResponse updateCourseApi(
            Long id, CourseApiRequest request) {

        Course course = courseRepository
                .findById(id).orElse(null);

        if (course == null) return null;

        Trainer trainer = trainerRepository
                .findById(request.getTrainerId())
                .orElse(null);

        if (trainer == null) return null;

        course.setName(request.getName());
        course.setCapacity(request.getCapacity());
        course.setTrainer(trainer);

        Course savedCourse = courseRepository.save(course);

        return toApiResponse(savedCourse);
    }

    private CourseApiResponse toApiResponse(Course course) {

        Trainer trainer = course.getTrainer();

        return new CourseApiResponse(
                course.getId(),
                course.getName(),
                course.getCapacity(),
                trainer != null ? trainer.getId() : null,
                trainer != null ? trainer.getName() : null
        );
    }
}
