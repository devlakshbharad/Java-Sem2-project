package School;
import java.sql.*;
import java.util.Hashtable;
import java.util.Scanner;

// Main class
public class user {
    public user() throws Exception {
    }

    public static void main(String[] args) throws Exception {
        // First create database and tables
        createDatabaseAndTables table = new createDatabaseAndTables();

        // Start verification (2-step login system)
        verify user = new verify();
    }
}

// Class for login and role verification system
class verify extends user {

    public verify() throws Exception {
        Boolean flag = true; // Loop controller

        // Objects of users
        Student object_student = new Student();
        Admin object_Admin = new Admin();
        Teacher object_Teacher = new Teacher();
        Parent object_Parent = new Parent();

        Scanner scanner=new Scanner(System.in);

        // Passwords stored in hashtable (for demo purpose)
        Hashtable<String , String> Password = new Hashtable<>();
        Password.put("Admin" , "Admin@123");
        Password.put("Teacher" , "Teacher@123");
        Password.put("Student" , "123456789");
        Password.put("Parent" , "Parent@123");

        // Start loop for user selection
        while (flag) {
            System.out.println("\n======================================");
            System.out.println("        Welcome to School App         ");
            System.out.println("======================================");
            System.out.println("Please select your role:");
            System.out.println("  1. Admin");
            System.out.println("  2. Teacher");
            System.out.println("  3. Student");
            System.out.println("  4. Parent");
            System.out.println("  0. Exit");

            int choice = 0;

            // Input handling for choice
            while (true) {
                try {
                    System.out.print("\nEnter your choice: ");
                    choice = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input!");
                    Thread.sleep(1500); // wait for 1.5 seconds
                    scanner.next(); // clear buffer
                }
            }

            // Switch case for user choice
            switch (choice) {
                // ======================= Admin =======================
                case 1:
                    Boolean pass = false;
                    while (!pass) {
                        System.out.println("\nUser Name: Admin");
                        System.out.print("Enter Password (or 0 to go back): ");
                        String Admin_Pass = scanner.next();
                        if (Admin_Pass.equals(Password.get("Admin"))) {
                            System.out.println("Login Successful as Admin.");
                            object_Admin.Show_Admin();
                            pass = true;
                        }
                        else if (Admin_Pass.equals("0")) {
                            new verify(); // go back to main menu
                        }
                        else {
                            System.out.println("Incorrect Password. Try again.");
                            Thread.sleep(1500);
                        }
                    }
                    break;

                // ======================= Teacher =======================
                case 2:
                    pass = false;
                    while (!pass) {
                        System.out.println("\nUser Name: Teacher");
                        System.out.print("Enter Password (or 0 to go back): ");
                        String Teacher_Pass = scanner.next();
                        if (Teacher_Pass.equals(Password.get("Teacher"))) {
                            System.out.println("Login Successful as Teacher.");
                            object_Teacher.check_Teacher();
                            pass = true;
                        }
                        else if (Teacher_Pass.equals("0")) {
                            new verify();
                        }
                        else {
                            System.out.println("Incorrect Password. Try again.");
                            Thread.sleep(1500);
                        }
                    }
                    break;

                // ======================= Student =======================
                case 3:
                    pass = false;
                    while (!pass) {
                        System.out.println("\nUser Name: Student");
                        System.out.print("Enter Password (or 0 to go back): ");
                        String Student_pass = scanner.next();
                        if (Student_pass.equals(Password.get("Student"))) {
                            System.out.println("Login Successful as Student.");
                            object_student.check_Student();
                            pass = true;
                        }
                        else if (Student_pass.equals("0")) {
                            new verify();
                        }
                        else {
                            System.out.println("Incorrect Password. Try again.");
                            Thread.sleep(1500);
                        }
                    }
                    break;

                // ======================= Parent =======================
                case 4:
                    pass = false;
                    while (!pass) {
                        System.out.println("\nUser Name: Parent");
                        System.out.print("Enter Password (or 0 to go back): ");
                        String Parent_pass = scanner.next();
                        if (Parent_pass.equals(Password.get("Parent"))) {
                            System.out.println("Login Successful as Parent.");
                            object_Parent.check_Parent();
                            pass = true;
                        }
                        else if (Parent_pass.equals("0")) {
                            new verify();
                        }
                        else {
                            System.out.println("Incorrect Password. Try again.");
                            Thread.sleep(1500);
                        }
                    }
                    break;

                // ======================= Exit =======================
                case 0:
                    int exit=1;
                    while (true) {
                        try {
                            System.out.print("Confirm Do You want to Exit School (Press 0) : ");
                            exit = scanner.nextInt();
                            break;
                        } catch (Exception e) {
                            System.out.println("Invalid input!");
                            Thread.sleep(1500); // wait for 1.5 seconds
                            scanner.next(); // clear buffer
                        }
                    }
                    if (exit==0){
                        System.out.println("\nThank you for using School App. Goodbye.");
                        flag = false; // stop loop
                    }
                    break;

                // ======================= Invalid case =======================
                default:
                    Thread.sleep(1000);
                    System.out.println("Please enter a valid choice (0 to 4).");
            }
        }

    }
}


// Class to create database and tables
class createDatabaseAndTables extends user {
    public createDatabaseAndTables() throws Exception {

        String db_url = "jdbc:mysql://localhost:3306/school_20";
        String db_user = "root";
        String db_password = "";

        try {
            // Connect to MySQL
            Connection connect = DriverManager.getConnection(db_url, db_user, db_password);
            Statement stmt = connect.createStatement();

            // Create Student Table
            String studentTable = "CREATE TABLE IF NOT EXISTS Student (" +
                    "Student_id INT AUTO_INCREMENT PRIMARY KEY," +
                    "Name VARCHAR(50)," +
                    "Roll_no VARCHAR(20)," +
                    "DOB VARCHAR(20)," +
                    "Standard INT," +
                    "Gender VARCHAR(10)," +
                    "Mobile VARCHAR(15)," +
                    "Gmail VARCHAR(50))";

            // Create Teacher Table
            String teacherTable = "CREATE TABLE IF NOT EXISTS Teacher (" +
                    "Teacher_id INT AUTO_INCREMENT PRIMARY KEY," +
                    "Name VARCHAR(50)," +
                    "Subject VARCHAR(30)," +
                    "Contact VARCHAR(20)," +
                    "Salary INT)";

            // Create Marksheet Table
            String marksheetTable = "CREATE TABLE IF NOT EXISTS Marksheet (" +
                    "Student_id INT," +
                    "ExamName VARCHAR(20)," +
                    "Maths INT," +
                    "Science INT," +
                    "SS INT," +
                    "English INT," +
                    "Total INT," +
                    "Percentage DOUBLE," +
                    "Result VARCHAR(20)," +
                    "FOREIGN KEY (Student_id) REFERENCES Student(Student_id))";

            // Create Fees Table
            String feesTable = "CREATE TABLE IF NOT EXISTS Fees (" +
                    "Student_id INT," +
                    "Remaining_fees DOUBLE," +
                    "Paid DOUBLE," +
                    "Total DOUBLE," +
                    "FOREIGN KEY (Student_id) REFERENCES Student(Student_id))";

            // Create Parents_Details Table
            String parentTable = "CREATE TABLE IF NOT EXISTS Parents_Details (" +
                    "Student_id INT," +
                    "Name VARCHAR(50)," +
                    "Contact VARCHAR(15)," +
                    "FOREIGN KEY (Student_id) REFERENCES Student(Student_id))";

            // Create Notice Table (fixed syntax)
            String Notice_record = "CREATE TABLE IF NOT EXISTS Notice (" +
                    "Notice_id INT AUTO_INCREMENT PRIMARY KEY," +
                    "Notice VARCHAR(100))";

            String ComplaintTable =
                    "CREATE TABLE IF NOT EXISTS Complaints (" +
                            "Complaint_id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "Student_id INT, " +
                            "Complaint_text LONGBLOB, " +
                            "Complaint_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                            "FOREIGN KEY (Student_id) REFERENCES Student(Student_id))";



            // Execute all create statements
            stmt.executeUpdate(studentTable);
            stmt.executeUpdate(teacherTable);
            stmt.executeUpdate(marksheetTable);
            stmt.executeUpdate(feesTable);
            stmt.executeUpdate(parentTable);
            stmt.executeUpdate(Notice_record);
            stmt.executeUpdate(ComplaintTable);

            System.out.println("\nDatabase connection successful.");
            System.out.println("All tables are created (if not already present).");

            stmt.close();
            connect.close();

        } catch (Exception e) {
            System.out.println("Error while creating database or tables.");
            e.printStackTrace();
        }
    }
}
