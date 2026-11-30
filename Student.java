public class Student {

    private String name;
    private int age;
    private String email;
    private String phoneNumber;
    private String stage;
    private String[] courses = new String[6]; // up to 6 courses
    private int courseCount;

    public Student(String name, int age, String email, String phoneNumber, String stage, String[] courses) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        // only take the first 6 if more are passed in
        courseCount = Math.min(courses.length, 6);
        for (int i = 0; i < courseCount; i++) {
            this.courses[i] = courses[i];
        }
    }

    public void printMe() {
        System.out.println("Name:  " + name);
        System.out.println("Age:   " + age);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Stage: " + stage);
        System.out.println("Courses (" + courseCount + "):");
        if (courseCount == 0) {
            System.out.println("  none");
        }
        for (int i = 0; i < courseCount; i++) {
            System.out.println("  " + (i + 1) + ". " + courses[i]);
        }
        System.out.println("------------------------------");
    }
}
