
package version6;

public class PieceWorkerEmployee extends Employee {

    private int totalPiecesFinished;
    private double ratePerPiece;

    public PieceWorkerEmployee(int empID, Name empName,
                               MyDate birthDate, MyDate dateHired,
                               int totalPiecesFinished,
                               double ratePerPiece) {

        super(empID, empName, birthDate, dateHired);

        setTotalPiecesFinished(totalPiecesFinished);
        setRatePerPiece(ratePerPiece);
    }

    public int getTotalPiecesFinished() {
        return totalPiecesFinished;
    }

    public double getRatePerPiece() {
        return ratePerPiece;
    }

    public void setTotalPiecesFinished(int totalPiecesFinished) {
        if (totalPiecesFinished < 0) {
            throw new IllegalArgumentException(
                    "Total pieces finished cannot be negative");
        }

        this.totalPiecesFinished = totalPiecesFinished;
    }

    public void setRatePerPiece(double ratePerPiece) {
        if (!Double.isFinite(ratePerPiece) || ratePerPiece < 0) {
            throw new IllegalArgumentException(
                    "Rate per piece cannot be negative or invalid");
        }

        this.ratePerPiece = ratePerPiece;
    }

    private double calculateBasicSalary() {
        final int bonusPieces = totalPiecesFinished / 100;

        return (totalPiecesFinished * ratePerPiece)
                + (bonusPieces * 10 * ratePerPiece);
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
                "ID: %d | Name: %-25s | Pieces: %d | Rate: %.2f%n",
                getEmpID(),
                getEmpName(),
                totalPiecesFinished,
                ratePerPiece
        );
    }
}
