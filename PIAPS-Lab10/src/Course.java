public class Course {

    private final int id;
    private final String name;
    private final int weeklyDuration;

    public Course(int id, String name, int weeklyDuration) {
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getWeeklyDuration() {
        return this.weeklyDuration;
    }
}
