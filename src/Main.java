public class Main {

    public static void main(String[] args) {
        double[] student1Grades = {2.2, 3.4, 2.1, 4.0, 2.0};
        double[] student2Grades = {3.7, 3.4, 3.1, 3.0, 4.0, 4.0};

        double gpa = getGPA(student1Grades);
        double gpa_ = getGPA(student2Grades);

        System.out.println("Student 1 GPA: " + gpa);
        System.out.println("Student 2 GPA: " + gpa_);
    }

    public static double getGPA(double[] grades) {
        double sum = 0.0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
}
