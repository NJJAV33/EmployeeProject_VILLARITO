
package version6;

public class CommissionEmployee extends Employee {

    private double totalSale;

    public CommissionEmployee(int empID, Name empName,
                              MyDate birthDate, MyDate dateHired,
                              double totalSale) {

        super(empID, empName, birthDate, dateHired);

        setTotalSale(totalSale);
    }

    public double getTotalSale() {
        return totalSale;
    }

    public void setTotalSale(double totalSale) {
        if (!Double.isFinite(totalSale) || totalSale < 0) {
            throw new IllegalArgumentException(
                    "Total sale cannot be negative or invalid");
        }

        this.totalSale = totalSale;
    }

    protected final double calculateCommission() {

        final double rate;

        if (totalSale < 10000) {
            rate = 0.05;
        } else if (totalSale < 20000) {
            rate = 0.10;
        } else if (totalSale < 30000) {
            rate = 0.15;
        } else {
            rate = 0.20;
        }

        return totalSale * rate;
    }

    @Override
    public double computeSalary(int currentMonth) {
        return calculateCommission()
                + getBirthdayBonus(currentMonth);
    }

    @Override
    public double computeSalary() {
        return calculateCommission();
    }

    @Override
    public void displayEmployee() {
        System.out.printf(
                "ID: %d | Name: %-25s | Sales: %.2f%n",
                getEmpID(),
                getEmpName(),
                totalSale
        );
    }
}
