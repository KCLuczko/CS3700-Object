public class Student {

    // shared by every student, goes up by 1 each time one is made
    private static int studentCount = 0;

    private String name;
    private DateOfBirth dateOfBirth;
    private String email;
    private String phoneNumber;
    private String stage;
    private String[] courses = new String[6]; // up to 6 courses
    private int courseCount;

    public Student(String name, DateOfBirth dateOfBirth, String email, String phoneNumber,
                   String stage, String[] courses) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        // only take the first 6 if more are passed in
        courseCount = Math.min(courses.length, 6);
        for (int i = 0; i < courseCount; i++) {
            this.courses[i] = courses[i];
        }

        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public static void printStudentCount() {
        System.out.println("Total students created: " + studentCount);
    }

    // prints everything about the student in a neat block
    public void printMe() {
        System.out.println("========================================");
        System.out.println("  STUDENT: " + name.toUpperCase());
        System.out.println("========================================");
        System.out.printf("  %-15s %s%n", "Date of Birth:", dateOfBirth);
        System.out.printf("  %-15s %d%n", "Age:", dateOfBirth.getAge());
        System.out.printf("  %-15s %s%n", "Email:", email);
        System.out.printf("  %-15s %s%n", "Phone:", phoneNumber);
        System.out.printf("  %-15s %s%n", "Stage:", stage);
        System.out.printf("  %-15s %d of 6%n", "Courses:", courseCount);
        System.out.println("----------------------------------------");
        if (courseCount == 0) {
            System.out.println("  No registered courses");
        }
        for (int i = 0; i < courseCount; i++) {
            System.out.printf("  %d. %s%n", i + 1, courses[i]);
        }
        System.out.println();
    }
}
