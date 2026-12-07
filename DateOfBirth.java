import java.time.LocalDate;

public class DateOfBirth {

    private final int month;
    private final int day;
    private final int year;

    public DateOfBirth(int month, int day, int year) {
        // LocalDate.of throws an error if the date isn't real, like 02/30
        LocalDate.of(year, month, day);
        this.month = month;
        this.day = day;
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getYear() {
        return year;
    }

    // works out the age from today's date
    public int getAge() {
        LocalDate birthday = LocalDate.of(year, month, day);
        LocalDate today = LocalDate.now();
        int age = today.getYear() - year;
        if (today.isBefore(birthday.withYear(today.getYear()))) {
            age--; // birthday hasn't happened yet this year
        }
        return age;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%d", month, day, year);
    }
}
