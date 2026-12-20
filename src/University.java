import java.util.*;

public class University {

    private final Set<Faculty> faculties = new LinkedHashSet<>();
    private final Set<Employee> employees = new LinkedHashSet<>();
    private final String name;

    public University(String name) {
        this.name = name;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public boolean assignCourse(Lecturer lecturer, Course course) {
        int courseId = course.getId();
        if (lecturer.hasCourse(courseId)) {
            return false;
        }
        lecturer.assignCourse(course);
        return true;
    }

    public static void main(String[] args) {
        University university = new University("ВГУ");
        Department department = new Department("Программирование", "Университетская пл., 1");
        Lecturer lecturer = new Lecturer("E-01", "Иванов Иван Иванович", "ivanov@example.org",
                "Программная инженерия", department, "Доцент");
        university.addEmployee(lecturer);
        Faculty faculty = new Faculty("Компьютерные науки", lecturer);
        faculty.addDepartment(department);
        university.addFaculty(faculty);
        Course course = new Course(10, "Проектирование информационных систем", 4);

        System.out.println("Университетская информационная система - " + university.name);
        System.out.println("Кафедра - " + department.getName());
        System.out.println("Преподаватель - " + lecturer.getName());
        System.out.println("Курс - " + course.getName());
        for (int attempt = 1; attempt <= 2; attempt++) {
            boolean added = university.assignCourse(lecturer, course);
            System.out.println("Попытка " + attempt + " - "
                    + (added ? "курс назначен" : "отказ, курс уже назначен"));
        }
        System.out.println("Курсов - " + lecturer.getCourses().size()
                + ", нагрузка - " + lecturer.getWeeklyHours() + " ч/нед.");
    }
}
