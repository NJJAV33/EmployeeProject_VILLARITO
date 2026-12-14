
package version6;

public final class BasePlusCommissionEmployee
        extends CommissionEmployee {

    private double baseSalary;

    public BasePlusCommissionEmployee(int empID, Name empName,
                                      MyDate birthDate, MyDate dateHired,
                                      double totalSale,
                                      double baseSalary) {

        super(empID, empName, birthDate, dateHired, totalSale);

        setBaseSalary(baseSalary);
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        if (!Double.isFinite(baseSalary) || baseSalary < 0) {
            throw new IllegalArgumentException(
                    "Base salary cannot be negative or invalid");
        }

        this.baseSalary = baseSalary;
    }

    @Override
    public double computeSalary(int currentMonth) {
        return baseSalary + super.computeSalary(currentMonth);
    }

    @Override
    public double computeSalary() {
        return baseSalary + super.computeSalary();
    }

    @Override
    public void displayEmployee() {
        System.out.printf(
                "ID: %d | Name: %-25s | Base Salary: %.2f | Sales: %.2f%n",
                getEmpID(),
                getEmpName(),
                baseSalary,
                getTotalSale()
        );
    }
}
