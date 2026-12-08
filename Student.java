public class Student {
    String name;
    String rollNumber;
    double marks;

    public Student(String name, String rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public double average() {
        return marks;
    }

    public String grade() {
        if (average() >= 80) {
            return "A";
        } else if (average() >= 80) {
            return "B";
        } else if (average() >= 70) {
            return "C";
        } else {
            return "F";
        }
    }
}