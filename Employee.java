public class Employee {

    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;


    // Constructor for new employee
    public Employee(
            String name,
            String email,
            String department,
            double salary) {

        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }
hgksahjlafsnjl

    // Constructor for existing employee
    public Employee(
            int id,
            String name,
            String email,
            String department,
            double salary) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
        // println("Hello"); // This line will cause a compilation error as it's not a valid statement
    }
}