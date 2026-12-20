import java.time.LocalDate;

public class Project {

    private final String name;
    private final LocalDate startDate;
    private final LocalDate endDate;

    public Project(String name, LocalDate startDate, LocalDate endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() {
        return this.name;
    }
}
