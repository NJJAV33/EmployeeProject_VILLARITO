
package version6;

import java.util.ArrayList;
import java.util.Objects;

public class EmployeeRoster {

    private final ArrayList<Employee> employees;

    public EmployeeRoster() {
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee emp) {

        Objects.requireNonNull(
                emp,
                "Employee cannot be null"
        );

        employees.add(emp);
    }

    public boolean removeEmployee(int empID) {

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getEmpID() == empID) {
                employees.remove(i);
                return true;
            }
        }

        return false;
    }

    public int countHE() {
        int count = 0;

        for (Employee emp : employees) {
            if (emp instanceof HourlyEmployee) {
                count++;
            }
        }

        return count;
    }

    public int countPWE() {
        int count = 0;

        for (Employee emp : employees) {
            if (emp instanceof PieceWorkerEmployee) {
                count++;
            }
        }

        return count;
    }

    public int countCE() {
        int count = 0;

        for (Employee emp : employees) {
            if (emp instanceof CommissionEmployee
                    && !(emp instanceof BasePlusCommissionEmployee)) {
                count++;
            }
        }

        return count;
    }

    public int countBPCE() {
        int count = 0;

        for (Employee emp : employees) {
            if (emp instanceof BasePlusCommissionEmployee) {
                count++;
            }
        }

        return count;
    }

    public void displayPayroll(int currentMonth) {

        if (currentMonth < 1 || currentMonth > 12) {
            throw new IllegalArgumentException(
                    "Current month must be between 1 and 12"
            );
        }

        System.out.println("======================================================================");
        System.out.println("POLYMORPHIC PAYROLL (Target Month: "
                + currentMonth + ")");
        System.out.println("======================================================================");

        for (final Employee emp : employees) {

            final double salary = emp.computeSalary(currentMonth);
            final double regularSalary = emp.computeSalary();

            final boolean bonusApplied = salary > regularSalary;

            System.out.printf(
                    "ID: %d | Name: %-25s | Payout: ₱%,.2f%s%n",
                    emp.getEmpID(),
                    emp.getEmpName(),
                    salary,
                    bonusApplied ? " (Bonus Applied)" : ""
            );
        }

        System.out.println("======================================================================");
        System.out.println("EMPLOYEE STATISTICS");
        System.out.println("Hourly Employees: " + countHE());
        System.out.println("Piece Worker Employees: " + countPWE());
        System.out.println("Commission Employees: " + countCE());
        System.out.println("Base Plus Commission Employees: " + countBPCE());
        System.out.println("Total Employees: " + employees.size());
        System.out.println("======================================================================");
    }

    public int getEmployeeCount() {
        return employees.size();
    }
}
