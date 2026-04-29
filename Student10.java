public class Student10 {
 String nim, name, className;
    int grade = -1;  // -1 means not graded yet

    public Student10(String nim, String name, String className) {
        this.nim = nim;
        this.name = name;
        this.className = className;
    }

    void grading(int grade) {
        this.grade = grade;
    }
}
