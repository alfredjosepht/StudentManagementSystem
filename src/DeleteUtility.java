public class DeleteUtility {
    public void deleteStudent(int id) {
        for (Student s : Database.students) {
            if (s.getId() == id) {
                Database.students.remove(s);
                System.out.println("Student Deleted Successfully\n");
                return;
            }
        }
        System.out.println("Student ID not found.\n");
    }
}