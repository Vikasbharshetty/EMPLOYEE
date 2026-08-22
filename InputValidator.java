public class InputValidator {

    public static boolean isValidName(String name) {

        return name != null
                && name.matches("[a-zA-Z ]+");
    }

    public static boolean isValidEmail(String email) {

        return email != null
                && email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
                );
    }

    public static boolean isValidDepartment(String department) {

        return department != null
                && department.matches("[a-zA-Z ]+");
    }

    public static boolean isValidSalary(double salary) {

        return salary > 0;
    }
    
}