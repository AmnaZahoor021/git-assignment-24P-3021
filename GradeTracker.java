public class GradeTracker {
    public static void main(String[] args) {
        Student student1 = new Student("Ali", "101", 85);
        Student student2 = new Student("Sara", "102", 90);
        Student student3 = new Student("Ahmed", "103", 78);

        System.out.println("Student Averages:");
        System.out.println(student1.name + ": " + student1.average());
        System.out.println(student2.name + ": " + student2.average());
        System.out.println(student3.name + ": " + student3.average());
    }
}
