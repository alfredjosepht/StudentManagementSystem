public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        SearchUtility search = new SearchUtility();
        DeleteUtility delete = new DeleteUtility();
        Menu menu = new Menu();

        while (true) {
            menu.showMenu();
            System.out.print("Enter Choice: ");
            int choice = InputHelper.sc.nextInt();
            InputHelper.sc.nextLine(); // Clear scanner buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = InputHelper.sc.nextInt();
                    InputHelper.sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = InputHelper.sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = InputHelper.sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = InputHelper.sc.nextDouble();

                    manager.addStudent(new Student(id, name, dept, cgpa));
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to Search: ");
                    int sId = InputHelper.sc.nextInt();
                    search.searchStudent(sId);
                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    int dId = InputHelper.sc.nextInt();
                    delete.deleteStudent(dId);
                    break;

                case 5:
                    System.out.println("Exiting System...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Option. Try again.\n");
            }
        }
    }
}