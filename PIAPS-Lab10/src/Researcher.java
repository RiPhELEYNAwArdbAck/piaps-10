import java.util.*;

public class Researcher extends Employee {

    private final Set<Department> departments = new LinkedHashSet<>();
    private final String researchArea;
    private final Map<Project, Integer> projectHours = new LinkedHashMap<>();

    public Researcher(String socialCode, String name, String email,
            String researchArea, Department department) {
        super(socialCode, name, email);
        this.researchArea = researchArea;
        departments.add(department);
    }

    public void assignDepartment(Department department) {
        departments.add(department);
    }

    public void joinProject(Project project, int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");
        projectHours.put(project, hours);
    }

    public Set<Project> getProjects() {
        return Collections.unmodifiableSet(projectHours.keySet());
    }

    public List<Department> getDepartments() {
        return List.copyOf(departments);
    }
}
