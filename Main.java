import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EmployeeService employeeService =
                new EmployeeService();

        while (true) {

            // =========================
            // MENU
            // =========================

            System.out.println(
                    "\n===== Employee Management System ====="
            );

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Find Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {

                choice = Integer.parseInt(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid choice. Please enter a number from 1 to 6."
                );

                continue;
            }


            switch (choice) {

                // =========================
                // ADD
                // =========================

                case 1:

                    System.out.println(
                            "\n--- Add Employee ---"
                    );

                    System.out.print("Enter name: ");
                    String name =
                            scanner.nextLine().trim();

                    System.out.print("Enter email: ");
                    String email =
                            scanner.nextLine().trim();

                    System.out.print("Enter department: ");
                    String department =
                            scanner.nextLine().trim();

                    System.out.print("Enter salary: ");

                    double salary;

                    try {

                        salary =
                                Double.parseDouble(
                                        scanner.nextLine().trim()
                                );

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "Invalid salary. Please enter a valid number."
                        );

                        break;
                    }

                    employeeService.addEmployee(
                            name,
                            email,
                            department,
                            salary
                    );

                    break;


                // =========================
                // VIEW
                // =========================

                case 2:

                    System.out.println(
                            "\n--- Employee List ---"
                    );

                    employeeService.viewEmployees();

                    break;


                // =========================
                // FIND
                // =========================

                case 3:

                    System.out.println(
                            "\n--- Find Employee ---"
                    );

                    System.out.print(
                            "Enter employee ID: "
                    );

                    int id;

                    try {

                        id = Integer.parseInt(
                                scanner.nextLine().trim()
                        );

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "Invalid ID. Please enter a number."
                        );

                        break;
                    }

                    employeeService.findEmployeeById(id);

                    break;


                // =========================
                // UPDATE
                // =========================

                case 4:

                    System.out.println(
                            "\n--- Update Employee ---"
                    );

                    System.out.print(
                            "Enter employee ID to update: "
                    );

                    int updateId;

                    try {

                        updateId =
                                Integer.parseInt(
                                        scanner.nextLine().trim()
                                );

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "Invalid ID. Please enter a number."
                        );

                        break;
                    }

                    System.out.print("Enter new name: ");

                    String updatedName =
                            scanner.nextLine().trim();

                    System.out.print("Enter new email: ");

                    String updatedEmail =
                            scanner.nextLine().trim();

                    System.out.print(
                            "Enter new department: "
                    );

                    String updatedDepartment =
                            scanner.nextLine().trim();

                    System.out.print("Enter new salary: ");

                    double updatedSalary;

                    try {

                        updatedSalary =
                                Double.parseDouble(
                                        scanner.nextLine().trim()
                                );

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "Invalid salary. Please enter a valid number."
                        );

                        break;
                    }

                    employeeService.updateEmployee(
                            updateId,
                            updatedName,
                            updatedEmail,
                            updatedDepartment,
                            updatedSalary
                    );

                    break;


                // =========================
                // DELETE
                // =========================

                case 5:

                    System.out.println(
                            "\n--- Delete Employee ---"
                    );

                    System.out.print(
                            "Enter employee ID to delete: "
                    );

                    int deleteId;

                    try {

                        deleteId =
                                Integer.parseInt(
                                        scanner.nextLine().trim()
                                );

                    } catch (NumberFormatException e) {

                        System.out.println(
                                "Invalid ID. Please enter a number."
                        );

                        break;
                    }

                    employeeService.deleteEmployee(
                            deleteId
                    );

                    break;


                // =========================
                // EXIT
                // =========================

                case 6:

                    System.out.println(
                            "Application closed."
                    );

                    scanner.close();

                    return;


                // =========================
                // INVALID CHOICE
                // =========================

                default:

                    System.out.println(
                            "Invalid choice. Please enter a number from 1 to 6."
                    );
            }
        }
    }
}