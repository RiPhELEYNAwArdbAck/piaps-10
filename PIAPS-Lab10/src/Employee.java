public class Employee {

    private final String socialCode;
    private final String name;
    private final String email;

    public Employee(String socialCode, String name, String email) {
        this.socialCode = socialCode;
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return this.name;
    }
}
