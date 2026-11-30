public class StudentDemo {

    public static void main(String[] args) {
        Student s1 = new Student("Jake Miller", 19, "jmiller@email.com", "207-555-0142", "Freshman",
                new String[] {"CS 1100", "MA 1050"});

        Student s2 = new Student("KC Luczko", 20, "kc@email.com", "207-555-0187", "Junior",
                new String[] {"CS 3700", "CS 3800", "Web Development", "Cloud Computing"});

        Student s3 = new Student("Marcus Lee", 23, "mlee@email.com", "207-555-0110", "Senior",
                new String[] {"CS 4100", "CS 4200", "CS 4500", "IS 4400", "EN 3100", "PH 2100"});

        s1.printMe();
        s2.printMe();
        s3.printMe();
    }
}
