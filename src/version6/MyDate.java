
package version6;

public final class MyDate implements Cloneable {

    private int day;
    private int month;
    private int year;

    public MyDate(int day, int month, int year) {
        validateDate(day, month, year);

        this.day = day;
        this.month = month;
        this.year = year;
    }

    private static void validateDate(int day, int month, int year) {

        if (month < 1 || month > 12 || year <= 1900) {
            throw new IllegalArgumentException("Invalid calendar date");
        }

        int[] daysInMonth = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        if (isLeapYear(year)) {
            daysInMonth[1] = 29;
        }

        if (day < 1 || day > daysInMonth[month - 1]) {
            throw new IllegalArgumentException(
                    "Invalid calendar date");
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 400 == 0)
                || (year % 4 == 0 && year % 100 != 0);
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public void setDay(int day) {
        validateDate(day, this.month, this.year);
        this.day = day;
    }

    public void setMonth(int month) {
        validateDate(this.day, month, this.year);
        this.month = month;
    }

    public void setYear(int year) {
        validateDate(this.day, this.month, year);
        this.year = year;
    }

    @Override
    public MyDate clone() {
        try {
            return (MyDate) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        String[] months = {
                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        };

        return String.format("%02d %s %d",
                day, months[month - 1], year);
    }
}
