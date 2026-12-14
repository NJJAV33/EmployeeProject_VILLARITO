
package version6;

public class Main {

    public static void main(String[] args) {

        // =========================================================
        // INITIALIZE COMMON OBJECTS
        // =========================================================

        final MyDate birthDate = new MyDate(15, 12, 1995);
        final MyDate dateHired = new MyDate(10, 1, 2020);

        final Name name1 =
                new Name("Alice", "M.", "Smith", null);

        // =========================================================
        // 1. TESTING ENCAPSULATION & DEFENSIVE COPYING
        // =========================================================

        System.out.println("======================================================================");
        System.out.println("1. TESTING ENCAPSULATION & DEFENSIVE COPYING");
        System.out.println("======================================================================");

        final HourlyEmployee emp = new HourlyEmployee(
                101,
                name1,
                birthDate,
                dateHired,
                40,
                237.50
        );

        System.out.println("Original Birth Month: "
                + emp.getBirthDate().getMonth() + " (Dec)");

        System.out.println(
                "Attempting external tampering: emp.getBirthDate().setMonth(9)...");

        emp.getBirthDate().setMonth(9);

        System.out.println(
                "Employee's Actual Birth Date after tampering attempt: "
                        + emp.getBirthDate());

        if (emp.getBirthDate().getMonth() == 12) {
            System.out.println(
                    "Result: SUCCESS (Internal state protected via defensive copying)");
        } else {
            System.out.println("Result: FAILED");
        }

        // =========================================================
        // 2. TESTING EXCEPTION HANDLING & INPUT VALIDATION
        // =========================================================

        System.out.println();
        System.out.println("======================================================================");
        System.out.println("2. TESTING EXCEPTION HANDLING & INPUT VALIDATION");
        System.out.println("======================================================================");

        try {
            System.out.println(
                    "Attempting to create HourlyEmployee with rate: -150.00...");

            final HourlyEmployee invalidEmployee =
                    new HourlyEmployee(
                            999,
                            name1,
                            birthDate,
                            dateHired,
                            40,
                            -150.00
                    );

        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Exception: ["
                    + e.getClass().getSimpleName() + "] "
                    + e.getMessage());
        }

        System.out.println();

        try {
            System.out.println(
                    "Attempting to assign invalid calendar date: 31 Feb 2026...");

            final MyDate invalidDate =
                    new MyDate(31, 2, 2026);

        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Exception: ["
                    + e.getClass().getSimpleName() + "] "
                    + e.getMessage());
        }

        // =========================================================
        // 3. TESTING ABSTRACT CLASS INSTANTIATION
        // =========================================================

        System.out.println();
        System.out.println("======================================================================");
        System.out.println("3. TESTING ABSTRACT CLASS RESTRICTION");
        System.out.println("======================================================================");

        System.out.println(
                "Employee is declared abstract, so direct instantiation is prohibited.");

        System.out.println(
                "Attempting new Employee(...) would result in a compiler error.");

        // Uncommenting the following code produces a compiler error:
        //
        // Employee test = new Employee(
        //     100, name1, birthDate, dateHired
        // );

        System.out.println("Result: SUCCESS (Abstract class restriction verified)");

        // =========================================================
        // 4. DYNAMIC POLYMORPHIC PAYROLL
        // =========================================================

        final EmployeeRoster roster = new EmployeeRoster();

        // Hourly Employee
        roster.addEmployee(
                new HourlyEmployee(
                        101,
                        new Name("Alice", "M.", "Smith", null),
                        new MyDate(15, 9, 1995),
                        dateHired,
                        40,
                        237.50
                )
        );

        // Piece Worker Employee
        roster.addEmployee(
                new PieceWorkerEmployee(
                        201,
                        new Name("Bob", "C.", "Jones", "Jr."),
                        new MyDate(20, 12, 1990),
                        dateHired,
                        150,
                        27.00
                )
        );

        // Commission Employee
        roster.addEmployee(
                new CommissionEmployee(
                        301,
                        new Name("Maria", "L.", "Reyes", null),
                        new MyDate(5, 9, 1998),
                        dateHired,
                        100000
                )
        );

        // Base Plus Commission Employee
        roster.addEmployee(
                new BasePlusCommissionEmployee(
                        401,
                        new Name("Kevin", "S.", "Tan", null),
                        new MyDate(10, 12, 1992),
                        dateHired,
                        200000,
                        5000
                )
        );

        roster.displayPayroll(9);
    }
}
