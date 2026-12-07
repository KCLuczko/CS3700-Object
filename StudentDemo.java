public class StudentDemo {

    public static void main(String[] args) {
        Student.printStudentCount(); // 0, nobody made yet

        // student 1: 2 courses
        Student s1 = new Student("Jake Miller", new DateOfBirth(3, 14, 2007),
                "jmiller@email.com", "207-555-0142", "Freshman",
                new String[] {"CS 1100", "MA 1050"});

        // student 2: 4 courses
        Student s2 = new Student("KC Luczko", new DateOfBirth(1, 1, 2000),
                "kc@email.com", "207-555-0187", "Junior",
                new String[] {"CS 3700", "CS 3800", "Web Development", "Cloud Computing"});

        // student 3: the max of 6 courses
        Student s3 = new Student("Marcus Lee", new DateOfBirth(11, 22, 2003),
                "mlee@email.com", "207-555-0110", "Senior",
                new String[] {"CS 4100", "CS 4200", "CS 4500", "IS 4400", "EN 3100", "PH 2100"});

        s1.printMe();
        s2.printMe();
        s3.printMe();

        Student.printStudentCount();
        System.out.println("getStudentCount() returns " + Student.getStudentCount());
    }
}
