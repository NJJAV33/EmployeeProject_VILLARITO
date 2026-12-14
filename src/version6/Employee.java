
package version6;

import java.util.Objects;

public abstract class Employee implements Cloneable {

    private final int empID;
    private Name empName;
    private MyDate birthDate;
    private MyDate dateHired;

    public Employee(int empID, Name empName,
                    MyDate birthDate, MyDate dateHired) {

        this.empID = empID;

        this.empName = Objects.requireNonNull(
                empName,
                "Employee name cannot be null"
        ).clone();

        this.birthDate = Objects.requireNonNull(
                birthDate,
                "Birth date cannot be null"
        ).clone();

        this.dateHired = Objects.requireNonNull(
                dateHired,
                "Date hired cannot be null"
        ).clone();
    }

    public final int getEmpID() {
        return empID;
    }

    public Name getEmpName() {
        return empName.clone();
    }

    public MyDate getBirthDate() {
        return birthDate.clone();
    }

    public MyDate getDateHired() {
        return dateHired.clone();
    }

    public void setEmpName(Name empName) {
        this.empName = Objects.requireNonNull(
                empName,
                "Employee name cannot be null"
        ).clone();
    }

    public void setBirthDate(MyDate birthDate) {
        this.birthDate = Objects.requireNonNull(
                birthDate,
                "Birth date cannot be null"
        ).clone();
    }

    public void setDateHired(MyDate dateHired) {
        this.dateHired = Objects.requireNonNull(
                dateHired,
                "Date hired cannot be null"
        ).clone();
    }

    public final double getBirthdayBonus(int currentMonth) {

        if (currentMonth < 1 || currentMonth > 12) {
            throw new IllegalArgumentException(
                    "Current month must be between 1 and 12"
            );
        }

        return birthDate.getMonth() == currentMonth
                ? 5000.00 : 0.00;
    }

    public abstract double computeSalary(int currentMonth);

    public abstract double computeSalary();

    public abstract void displayEmployee();

    @Override
    public Employee clone() {
        try {
            Employee copy = (Employee) super.clone();

            copy.empName = this.empName.clone();
            copy.birthDate = this.birthDate.clone();
            copy.dateHired = this.dateHired.clone();

            return copy;

        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
