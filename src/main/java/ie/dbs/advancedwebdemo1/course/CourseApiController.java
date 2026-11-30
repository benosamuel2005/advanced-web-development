
package ie.dbs.advancedwebdemo1.course;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseApiController {

    private final CourseService courseService;

    public CourseApiController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<CourseApiResponse>> getCourses() {
        return ResponseEntity.ok(
                courseService.getCourseApiList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseApiResponse> getCourseById(
            @PathVariable Long id) {

        CourseApiResponse course =
                courseService.getCourseApiById(id);

        if (course == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(course);
    }

    @PostMapping
    public ResponseEntity<CourseApiResponse> createCourse(
            @Valid @RequestBody CourseApiRequest request) {

        CourseApiResponse createdCourse =
                courseService.createCourseApi(request);

        if (createdCourse == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdCourse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseApiResponse> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseApiRequest request) {

        if (courseService.getCourseById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        CourseApiResponse updatedCourse =
                courseService.updateCourseApi(id, request);

        if (updatedCourse == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(updatedCourse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Long id) {

        boolean deleted = courseService.deleteCourse(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
