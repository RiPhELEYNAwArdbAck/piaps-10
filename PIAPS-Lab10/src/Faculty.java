import java.util.*;

public class Faculty {

    private final Set<Department> departments = new LinkedHashSet<>();
    private final Employee dean;
    private final String name;

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }
}
