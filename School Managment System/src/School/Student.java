package School;
import java.sql.*;
import java.util.Scanner;

public class Student {
    Admin object_Admin = new Admin();
    Teacher object_Teacher = new Teacher();


    Scanner scanner=new Scanner(System.in);
    Boolean flag = true;

    String db_url="jdbc:mysql://localhost:3306/school_20";
    String db_user="root";
    String db_password="";
    Connection connect= DriverManager.getConnection(db_url,db_user,db_password);
    Statement state3=connect.createStatement();

    public Student() throws Exception {}
    int sid=0;

    public void check_Student() throws Exception {
        boolean authenticated = false;

        while (!authenticated) {
            System.out.println("******************************");
            System.out.println("Welcome Student");

            // Read Student ID safely
            while (true) {
                try {
                    System.out.print("Enter Username (Student ID): ");
                    sid = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numeric digits only.");
                    scanner.nextLine();
                }
            }

            int pass = 0;
            // Read Password (Roll No) safely
            while (true) {
                try {
                    System.out.print("Enter Your Pass (Roll No): ");
                    pass = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numeric digits only.");
                    scanner.nextLine();
                }
            }

            // Query to get all students
            String selectQuery = "SELECT * FROM Student";
            ResultSet resultSet = state3.executeQuery(selectQuery);

            while (resultSet.next()) {
                int checkSid = resultSet.getInt(1);
                int checkPass = resultSet.getInt(3);

                if (checkSid == sid && checkPass == pass) {
                    authenticated = true;
                    String name = resultSet.getString(2);
                    System.out.println("Welcome " + name);
                    Show_Studnet(sid);
                    break;
                }
            }

            if (!authenticated) {
                System.out.println("Invalid Username or Password. Please try again.");
                Thread.sleep(2000); // pause before retry
            }
        }
    }


    void Show_Studnet(int sid) throws Exception {
        flag = true;  // Ensure flag is true when entering the loop
        do {
            System.out.println("\nChoose an option:");
            System.out.println("  1. View Your Details");
            System.out.println("  2. View Marksheet");
            System.out.println("  3. View Fees");
            System.out.println("  4. View Parents Details");
            System.out.println("  5. View Notice Board");
            System.out.println("  0. Exit");

            int choice = 0;

            // Input validation for menu choice
            while (true) {
                try {
                    System.out.print("Enter your choice: ");
                    choice = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a valid integer.");
                    scanner.nextLine();  // Clear the invalid input from buffer
                }
            }

            switch (choice) {
                case 1:
                    object_Admin.showStudentDetails(sid);
                    break;

                case 2:
                    getMarks(sid);
                    break;

                case 3:
                    getfees(sid);
                    break;

                case 4:
                    object_Admin.showParentDetails(sid);
                    break;

                case 5:
                   object_Teacher.Notice.showNotices();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    new verify();
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a proper option.");
                    System.out.println();
                    break;
            }
        } while (flag);
    }


    void getMarks(int studentId) throws SQLException {
        String query = "SELECT * FROM Marksheet WHERE Student_id = ?";
        PreparedStatement pst = connect.prepareStatement(query);
        pst.setInt(1, studentId);
        ResultSet rs = pst.executeQuery();

        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println("Student ID: " + rs.getInt("Student_id"));
            System.out.println("Exam Name: " + rs.getString("ExamName"));
            System.out.println("Maths: " + rs.getInt("Maths"));
            System.out.println("Science: " + rs.getInt("Science"));
            System.out.println("SS: " + rs.getInt("SS"));
            System.out.println("English: " + rs.getInt("English"));
            System.out.println("Total: " + rs.getInt("Total"));
            System.out.println("Percentage: " + rs.getDouble("Percentage"));
            System.out.println("Result: " + rs.getString("Result"));
            System.out.println("---------------------------");
        }
        if (found!=true) {
            System.out.println("No Marks found for Student ID " + studentId);
        }
    }


    void getfees(int sid) {
        String select = "SELECT * FROM Fees WHERE Student_id = " + sid;
        try {
            ResultSet result = state3.executeQuery(select);
            boolean found = false;

            while (result.next()) {
                found = true;
                // Assuming the columns are ordered as: Student_id, Total_fees, Paid, Remaining
                System.out.printf("Roll: %d | Total Fees: %.2f | Paid: %.2f | Remaining: %.2f%n",
                        result.getInt("Student_id"),
                        result.getDouble("Total"),
                        result.getDouble("Paid"),
                        result.getDouble("Remaining_fees"));
            }

            if (!found) {
                System.out.println("No fees details found for Student ID: " + sid);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving fees details: " + e.getMessage());
        }
    }

}

