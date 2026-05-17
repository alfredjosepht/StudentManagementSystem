public class SearchUtility {
    public void searchStudent(int id) {
        for (Student s : Database.students) {
            if (s.getId() == id) {
                System.out.println("Student Found: " + s + "\n");
                return;
            }
        }
        System.out.println("Student ID not found.\n");
    }
}