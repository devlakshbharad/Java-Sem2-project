package School;
import java.sql.*;
import java.util.Scanner;

public class Parent {
    Student object_student=new Student();
    Teacher object_Teacher=new Teacher();

    Scanner scanner=new Scanner(System.in);
    Boolean flag = true;

    String db_url="jdbc:mysql://localhost:3306/school_20";
    String db_user="root";
    String db_password="";
    Connection connect= DriverManager.getConnection(db_url,db_user,db_password);
    Statement state3=connect.createStatement();

    public Parent() throws Exception {}

    public void check_Parent() throws Exception {
        boolean Checker = false;  // track if login successful
        int sid = 0;

        while (!Checker) {
            try {
                System.out.println("******************************");
                System.out.println("        Welcome Parent         ");
                System.out.println("******************************");

                // Handle input for Username (SiD)
                System.out.print("Enter Username (Student ID): ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Username must be a number. Please try again.");
                    scanner.next(); // discard invalid input
                    System.out.print("Enter Username (Student ID): ");
                }
                sid = scanner.nextInt();

                // Handle input for Password (Roll Number)
                System.out.print("Enter Your Password (Roll Number): ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Password must be a number. Please try again.");
                    scanner.next(); // discard invalid input
                    System.out.print("Enter Your Password (Roll Number): ");
                }
                int pass = scanner.nextInt();

                String selectQuery = "SELECT * FROM Student";
                ResultSet result = state3.executeQuery(selectQuery);

                boolean found = false;
                while (result.next()) {
                    int checkSid = result.getInt(1);
                    int checkPass = result.getInt(3);

                    if ((checkSid == sid) && (checkPass == pass)) {
                        found = true;
                        System.out.println("\nLogin successful. Welcome, " + result.getString(2) + "!");
                        ShowParent(checkSid);
                        break;
                    }
                }

                if (!found) {
                    System.out.println("\nInvalid username or password. Please try again.\n");
                    Thread.sleep(2000);
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                if (scanner.hasNext()) scanner.next(); // clear scanner buffer
            }
        }
    }



    void ShowParent(int sid) throws Exception {
        do {
            System.out.println("\nChoose an option:");
            System.out.println("  1. View Your Details");
            System.out.println("  2. View Marksheet");
            System.out.println("  3. View Fees");
            System.out.println("  4. Fees deposit");
            System.out.println("  5. Give Complain");
            System.out.println("  0. Exit");

            int choice=0;

            while (true) {
                try {
                    System.out.print("Enter your choice: ");
                    choice = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid! Enter a valid integer.");
                    scanner.next();
                }
            }

            switch (choice) {
                case 1: Parents_details(sid);
                    break;

                case 2: object_student.getMarks(sid);
                    break;

                case 3: object_student.getfees(sid);
                    break;

                case 4:
                    FeesDeposit(sid);
                    break;

                case 5:
                   object_Teacher.complaint(sid);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    new verify();
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid choice , Please enter a valid option from the menu.");
                    System.out.println();
            }
        }
        while (flag) ;

    }

    void Parents_details(int sid) throws SQLException {
        String select="select * from Parents_details where Student_id="+sid;
        Boolean isParent=state3.execute(select)  ;
        if (isParent) {
            ResultSet result = state3.executeQuery(select);
            while (result.next()) {
                System.out.println("Student ID: " + result.getInt(1) +
                        " | Parent Name : " + result.getString(2) +
                        " | Parents contact : " + result.getString(3));
            }
        }
        else {
            System.out.println("No Such Parent Details Exists");
        }

    }
    void FeesDeposit(int sid) throws SQLException {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        String fetch = "SELECT Remaining_fees, Paid FROM Fees WHERE Student_id=" + sid;
        ResultSet result = state3.executeQuery(fetch);

        if (result.next()) {
            double Remaining_fees = result.getDouble(1);
            double paid = result.getDouble(2);

            if (amount <= Remaining_fees) {
                Remaining_fees = Remaining_fees - amount;
                paid = paid + amount;

                String update = "UPDATE Fees SET Remaining_fees = ?, Paid = ? WHERE Student_id = ?";
                PreparedStatement ps = connect.prepareStatement(update);
                ps.setDouble(1, Remaining_fees);
                ps.setDouble(2, paid);
                ps.setInt(3, sid);

                int r = ps.executeUpdate();
                if (r > 0) {
                    System.out.println("Payment Done Successfully");
                }

            } else {
                System.out.println("Deposit amount exceeds remaining fees!");
            }
        } else {
            System.out.println("No Such Fees Details Exist");
        }
    }


}


