import java.util.*;

public class Lecturer extends Researcher {

    private final Map<Integer, Course> courses = new LinkedHashMap<>();
    private final String title;

    public Lecturer(String socialCode, String name, String email,
            String researchArea, Department department, String title) {
        super(socialCode, name, email, researchArea, department);
        this.title = title;
    }

    public boolean hasCourse(int courseId) {
        return courses.containsKey(courseId);
    }

    public void assignCourse(Course course) {
        courses.putIfAbsent(course.getId(), course);
    }

    public List<Course> getCourses() {
        return List.copyOf(courses.values());
    }

    public int getWeeklyHours() {
        return courses.values().stream().mapToInt(Course::getWeeklyDuration).sum();
    }
}
