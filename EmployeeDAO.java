import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class EmployeeDAO {

    // =========================================================
    // ADD EMPLOYEE
    // =========================================================

    public void addEmployee(Employee employee) {

        String sql = """
                INSERT INTO employees
                (name, email, department, salary)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());

            statement.executeUpdate();

            System.out.println(
                    "Employee added successfully."
            );

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println(
                    "Email already exists. Please use a different email."
            );

        } catch (SQLException e) {

            System.out.println(
                    "Database error while adding employee."
            );

            e.printStackTrace();
        }
    }


    // =========================================================
    // VIEW ALL EMPLOYEES
    // =========================================================

    public void viewEmployees() {

        String sql = "SELECT * FROM employees";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println(
                        "ID: " +
                        resultSet.getInt("id")
                );

                System.out.println(
                        "Name: " +
                        resultSet.getString("name")
                );

                System.out.println(
                        "Email: " +
                        resultSet.getString("email")
                );

                System.out.println(
                        "Department: " +
                        resultSet.getString("department")
                );

                System.out.println(
                        "Salary: " +
                        resultSet.getDouble("salary")
                );

                System.out.println(
                        "-------------------------"
                );
            }

            if (!found) {

                System.out.println(
                        "No employees found."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database error while retrieving employees."
            );

            e.printStackTrace();
        }
    }


    // =========================================================
    // FIND EMPLOYEE BY ID
    // =========================================================

    public void findEmployeeById(int id) {

        String sql =
                "SELECT * FROM employees WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    System.out.println(
                            "ID: " +
                            resultSet.getInt("id")
                    );

                    System.out.println(
                            "Name: " +
                            resultSet.getString("name")
                    );

                    System.out.println(
                            "Email: " +
                            resultSet.getString("email")
                    );

                    System.out.println(
                            "Department: " +
                            resultSet.getString("department")
                    );

                    System.out.println(
                            "Salary: " +
                            resultSet.getDouble("salary")
                    );

                } else {

                    System.out.println(
                            "Employee with ID " +
                            id +
                            " not found."
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database error while finding employee."
            );

            e.printStackTrace();
        }
    }


    // =========================================================
    // UPDATE EMPLOYEE
    // =========================================================

    public void updateEmployee(Employee employee) {

        String sql = """
                UPDATE employees
                SET name = ?,
                    email = ?,
                    department = ?,
                    salary = ?
                WHERE id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            statement.setInt(5, employee.getId());

            int rows =
                    statement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Employee updated successfully."
                );

            } else {

                System.out.println(
                        "Employee with ID " +
                        employee.getId() +
                        " not found."
                );
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println(
                    "Email already exists. Please use a different email."
            );

        } catch (SQLException e) {

            System.out.println(
                    "Database error while updating employee."
            );

            e.printStackTrace();
        }
    }


    // =========================================================
    // DELETE EMPLOYEE
    // =========================================================

    public void deleteEmployee(int id) {

        String sql =
                "DELETE FROM employees WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows =
                    statement.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Employee deleted successfully."
                );

            } else {

                System.out.println(
                        "Employee with ID " +
                        id +
                        " not found."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database error while deleting employee."
            );

            e.printStackTrace();
        }
    }
}