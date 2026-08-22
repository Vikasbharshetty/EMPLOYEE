public class EmployeeService {

    private EmployeeDAO employeeDAO;

    public EmployeeService() {
        employeeDAO = new EmployeeDAO();
    }

    // =========================
    // ADD EMPLOYEE
    // =========================

    public void addEmployee(
            String name,
            String email,
            String department,
            double salary) {

        // Validate name
        if (!InputValidator.isValidName(name)) {
            System.out.println(
                    "Invalid name. Name should contain only letters and spaces."
            );
            return;
        }

        // Validate email
        if (!InputValidator.isValidEmail(email)) {
            System.out.println(
                    "Invalid email format."
            );
            return;
        }

        // Validate department
        if (!InputValidator.isValidDepartment(department)) {
            System.out.println(
                    "Invalid department. Department should contain only letters and spaces."
            );
            return;
        }

        // Validate salary
        if (!InputValidator.isValidSalary(salary)) {
            System.out.println(
                    "Salary must be greater than 0."
            );
            return;
        }

        Employee employee =
                new Employee(
                        name,
                        email,
                        department,
                        salary
                );

        employeeDAO.addEmployee(employee);
    }


    // =========================
    // VIEW EMPLOYEES
    // =========================

    public void viewEmployees() {

        employeeDAO.viewEmployees();
    }


    // =========================
    // FIND EMPLOYEE
    // =========================

    public void findEmployeeById(int id) {

        if (id <= 0) {
            System.out.println(
                    "Employee ID must be greater than 0."
            );
            return;
        }

        employeeDAO.findEmployeeById(id);
    }


    // =========================
    // UPDATE EMPLOYEE
    // =========================

    public void updateEmployee(
            int id,
            String name,
            String email,
            String department,
            double salary) {

        // Validate ID
        if (id <= 0) {
            System.out.println(
                    "Employee ID must be greater than 0."
            );
            return;
        }

        // Validate name
        if (!InputValidator.isValidName(name)) {
            System.out.println(
                    "Invalid name. Name should contain only letters and spaces."
            );
            return;
        }

        // Validate email
        if (!InputValidator.isValidEmail(email)) {
            System.out.println(
                    "Invalid email format."
            );
            return;
        }

        // Validate department
        if (!InputValidator.isValidDepartment(department)) {
            System.out.println(
                    "Invalid department. Department should contain only letters and spaces."
            );
            return;
        }

        // Validate salary
        if (!InputValidator.isValidSalary(salary)) {
            System.out.println(
                    "Salary must be greater than 0."
            );
            return;
        }

        Employee employee =
                new Employee(
                        id,
                        name,
                        email,
                        department,
                        salary
                );

        employeeDAO.updateEmployee(employee);
    }


    // =========================
    // DELETE EMPLOYEE
    // =========================

    public void deleteEmployee(int id) {

        if (id <= 0) {
            System.out.println(
                    "Employee ID must be greater than 0."
            );
            return;
        }

        employeeDAO.deleteEmployee(id);
    }
}