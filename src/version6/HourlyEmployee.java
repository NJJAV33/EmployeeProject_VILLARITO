
package version6;

public class HourlyEmployee extends Employee {

    private float totalHoursWorked;
    private double ratePerHour;

    public HourlyEmployee(int empID, Name empName,
                          MyDate birthDate, MyDate dateHired,
                          float totalHoursWorked,
                          double ratePerHour) {

        super(empID, empName, birthDate, dateHired);

        setTotalHoursWorked(totalHoursWorked);
        setRatePerHour(ratePerHour);
    }

    public float getTotalHoursWorked() {
        return totalHoursWorked;
    }

    public double getRatePerHour() {
        return ratePerHour;
    }

    public void setTotalHoursWorked(float totalHoursWorked) {
        if (!Float.isFinite(totalHoursWorked)
                || totalHoursWorked < 0) {
            throw new IllegalArgumentException(
                    "Total hours worked cannot be negative or invalid");
        }

        this.totalHoursWorked = totalHoursWorked;
    }

    public void setRatePerHour(double ratePerHour) {
        if (!Double.isFinite(ratePerHour) || ratePerHour < 0) {
            throw new IllegalArgumentException(
                    "Rate per hour cannot be negative or invalid");
        }

        this.ratePerHour = ratePerHour;
    }

    private double calculateBasicSalary() {
        final double regularHours = Math.min(totalHoursWorked, 40);
        final double overtimeHours = Math.max(totalHoursWorked - 40, 0);

        return (regularHours * ratePerHour)
                + (overtimeHours * ratePerHour * 1.5);
    }

    @Override
    public double computeSalary(int currentMonth) {
        return calculateBasicSalary()
                + getBirthdayBonus(currentMonth);
    }

    @Override
    public double computeSalary() {
        return calculateBasicSalary();
    }

    @Override
    public void displayEmployee() {
        System.out.printf(
                "ID: %d | Name: %-25s | Hours: %.2f | Rate: %.2f%n",
                getEmpID(),
                getEmpName(),
                totalHoursWorked,
                ratePerHour
        );
    }
}
