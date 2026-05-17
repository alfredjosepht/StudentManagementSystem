public class StudentManager {
    public void addStudent(Student student) {
        Database.students.add(student);
        System.out.println("Student Added Successfully\n");
    }

    public void viewStudents() {
        if (Database.students.isEmpty()) {
            System.out.println("No student records found.\n");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : Database.students) {
            System.out.println(s);
        }
        System.out.println();
    }
}