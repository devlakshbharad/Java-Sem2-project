package School;

import java.io.*;
import java.sql.*;
import java.util.Scanner;

public class Teacher {
    Admin object_Admin=new Admin();
    NoticeBoard Notice=new NoticeBoard();
    Scanner scanner=new Scanner(System.in);
    StringQueue Option =new StringQueue(15);
    Boolean flag = true;

    String db_url="jdbc:mysql://localhost:3306/school_20";
    String db_user="root";
    String db_password="";
    Connection connect= DriverManager.getConnection(db_url,db_user,db_password);
    Statement state = connect.createStatement();

    public Teacher() throws Exception {
        Option.enqueue("Choose an option:");
        Option.enqueue("  1. View Your Details");
        Option.enqueue("  2. Add Student Details");
        Option.enqueue("  3. Get Student Details");
        Option.enqueue("  4. Set Marks");
        Option.enqueue("  5. View Class Marksheet");
        Option.enqueue("  6. Update Parent Details");
        Option.enqueue("  7. View Parent Details");
        Option.enqueue("  8. Add Notice");
        Option.enqueue("  9. Remove Notice");
        Option.enqueue("  10. Complain");
        Option.enqueue("  0. Exit");

    }


    public void check_Teacher() throws Exception {
        boolean Check = false;
        int tid = 0;

        while (!Check) {
            System.out.println("******************************");
            System.out.println("Welcome Teacher");
            System.out.println("******************************");

            // Safe input for Teacher ID (tid)
            while (true) {
                try {
                    System.out.print("Enter your Username (Teacher ID - TiD): ");
                    tid = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numeric digits only.");
                    scanner.nextLine(); // Clear invalid input
                }
            }

            // Input for password (subject)
            System.out.print("Enter Your Password (Subject): ");
            String pass = scanner.next();

            System.out.println();

            // Query to select all teachers
            String selectQuery = "SELECT * FROM Teacher";
            ResultSet resultSet = state.executeQuery(selectQuery);

            // Check credentials
            while (resultSet.next()) {
                int checkTid = resultSet.getInt(1);
                String checkPass = resultSet.getString(3);

                if (checkTid == tid && checkPass.equalsIgnoreCase(pass)) {
                    Check = true;
                    String name = resultSet.getString(2);
                    System.out.println("Hello " + name + "!");
                    Show_Teacher(tid);
                    break;
                }
            }

            if (!Check) {
                System.out.println("Invalid Username or Password. Please try again.");
                Thread.sleep(2000); // Pause before retrying
            }
        }
    }


    void Show_Teacher(int tid) throws Exception {
        flag = true; // Ensure flag is true to enter the loop

        do {
            Option.display();

            int choice = 0;

            // Validate menu choice input
            while (true) {
                try {
                    System.out.print("Enter your choice: ");
                    choice = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a valid integer.");
                    scanner.nextLine(); // Clear invalid input
                }
            }

            switch (choice) {
                case 1:
                    showTeacher(tid);
                    break;

                case 2:
                    object_Admin.addStudentDetails();
                    break;

                case 3:
                    int searchID;
                    while (true) {
                        try {
                            System.out.println("Enter 0 to view ALL Students.");
                            System.out.print("Enter a specific Student ID: ");
                            searchID = scanner.nextInt();

                            if (searchID == 0) {
                                object_Admin.allStudentDetails();
                                break;
                            } else if (searchID > 0) {
                               object_Admin.showStudentDetails(searchID);
                                break;
                            } else {
                                System.out.println("Student ID must be greater than 0.");
                            }
                        } catch (Exception e) {
                            System.out.println("Invalid input! Please enter a numeric Student ID.");
                            scanner.nextLine();
                        }
                    }
                    break;

                case 4:
                    SetMarks();
                    break;

                case 5:
                    System.out.print("Enter class to get Marksheet: ");
                    int searchClass = scanner.nextInt();
                    object_Admin.showClassMarksheet(searchClass);
                    break;

                case 6:
                    System.out.print("Enter Student_ID to Update Details: ");
                    int searchSID = scanner.nextInt();
                    updateParent(searchSID);
                    break;

                case 7:
                    System.out.print("Enter Student_ID to get Parents Details: ");
                    int searchParent = scanner.nextInt();
                    object_Admin.showParentDetails(searchParent);
                    break;

                case 8:
                    System.out.print("Enter Notice to be added: ");
                    String note = scanner.next();
                    Notice.addNotice(note);
                    break;

                case 9:
                    Notice.removeFirstNotice();
                    break;

                case 10:
                    System.out.print("Enter Student ID for Complain: ");
                    int sid= scanner.nextInt();
                    complaint(sid);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    new verify();
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a proper option.\n");
                    break;
            }
        } while (flag);
    }

    void showTeacher(int teacher_searchD) throws SQLException {
        String query = "SELECT * FROM Teacher WHERE Teacher_id = " + teacher_searchD;
        ResultSet result = state.executeQuery(query);

        boolean found = false;
        while (result.next()) {
            found = true;
            System.out.println("ID      : " + result.getInt("Teacher_id"));
            System.out.println("Name    : " + result.getString("Name"));
            System.out.println("Subject : " + result.getString("Subject"));
            System.out.println("Contact : " + result.getString("Contact"));
            System.out.println("Salary  : " + result.getInt("Salary"));
            System.out.println("-----------------------------------");
        }
        if (!found) {
            System.out.println("No teacher found with ID " + teacher_searchD);
        }
    }


    void SetMarks() throws SQLException {
        String query = "SELECT Student_id FROM Student";
        ResultSet rs = state.executeQuery(query);
        System.out.print("Enter Name Of Exam : ");
        String exam= scanner.next();
        scanner.nextLine();

       while (rs.next()) {
           int ID= rs.getInt(1);

           int maths=0;
           while (true) {
               try {
                   System.out.print("Enter Maths marks for SID="+ID+" ~>");
                   maths = scanner.nextInt();
                   break;
               } catch (Exception e) {
                   System.out.println("Invalid! Enter a valid integer.");
                   scanner.next();
               }
           }

           int sci=0;
           while (true) {
               try {
                   System.out.print("Enter Science marks for SID="+ID+" ~>");

                   sci = scanner.nextInt();
                   break;
               } catch (Exception e) {
                   System.out.println("Invalid! Enter a valid integer.");
                   scanner.next();
               }
           }

           int ss=0;
           while (true) {
               try {
                   System.out.print("Enter SS marks for SID="+ID+" ~>");

                   ss = scanner.nextInt();
                   break;
               } catch (Exception e) {
                   System.out.println("Invalid! Enter a valid integer.");
                   scanner.next();
               }
           }

           int eng=0;
           while (true) {
               try {
                   System.out.print("Enter English marks for SID="+ID+" ~>");

                   eng = scanner.nextInt();
                   break;
               } catch (Exception e) {
                   System.out.println("Invalid! Enter a valid integer.");
                   scanner.next();
               }
           }

           int total = maths+sci+ss+eng;
           Double percentage= (double) (total/4);
           String status="";
           if (percentage>33.33){
               status="Pass";
           }
           else {
               status="Fail";
           }

           CallableStatement cstmt = connect.prepareCall("{call Setmarks(? , ? , ? , ? , ? , ? , ? , ? , ?)}");
           cstmt.setInt(1, ID);
           cstmt.setString(2, exam);
           cstmt.setInt(3, maths);
           cstmt.setInt(4, sci);
           cstmt.setInt(5, ss);
           cstmt.setInt(6, eng);
           cstmt.setInt(7, total);
           cstmt.setDouble(8, percentage);
           cstmt.setString(9, status);
           int r =cstmt.executeUpdate();
           if(r==0){
               System.out.println("Failed to add marks");
           }
           else {
               System.out.println("Marks Added Succefully for Student_ID "+ID);
           }
       }

    }

    void updateParent(int sid) throws SQLException {
        boolean isStudent=false;
        String select = "select * from Student";

        ResultSet result = state.executeQuery(select);
        while (result.next()) {
            if (result.getInt(1)==sid){
                isStudent=true;
                System.out.print("Enter Parent New Name: ");
                String parentName = scanner.next().trim();

                System.out.print("Enter Parent New Mobile NO: ");
                String parentMobile="";
                do {
                    parentMobile = scanner.next();
                    scanner.nextLine();
                    if (parentMobile.length() == 10 &&
                            parentMobile.matches("[0-9]+") &&
                            (parentMobile.startsWith("9") || parentMobile.startsWith("8") || parentMobile.startsWith("7"))) {
                        break;
                    } else {
                        System.out.print("Enter a valid Mobile NO (Contains 10 digit only) : ");
                    }
                } while (true);

                String updateQuery = "UPDATE Parents_details SET name = ?, contact = ? WHERE Student_id = "+sid;
                PreparedStatement pst = connect.prepareStatement(updateQuery);
                pst.setString(1, parentName);
                pst.setString(2, parentMobile);
                int rows = pst.executeUpdate();
                if (rows>0){
                    System.out.println("Parents Details Updated Successfully");
                }

            }
        }
        if (isStudent==false){
            System.out.println("Invalid Student ID");
        }
    }
    void complaint(int sid) throws SQLException, IOException {
        String select = "SELECT * FROM Student WHERE Student_id = " + sid;
        ResultSet result = state.executeQuery(select);
        String fileName="";
        if (result.next()) {
            String name = result.getString(2);
            String rollNo = result.getString(3);
            String grade = result.getString(5);
            String phone = result.getString(7);
            fileName = "Complaint_" + sid + ".txt";

            try{
                FileWriter fw= new FileWriter(fileName);
                BufferedWriter writer = new BufferedWriter(fw) ;
                writer.write("Name           : " + name);
                writer.newLine();
                writer.write("Roll No        : " + rollNo);
                writer.newLine();
                writer.write("Grade          : " + grade);
                writer.newLine();
                writer.write("Mobile Number  : " + phone);
                writer.newLine();

                scanner.nextLine();
                System.out.println("Enter your complaint:");
                String complaint = scanner.nextLine();

                writer.write("Complaint      : " + complaint);
                writer.newLine();
                writer.write("--------------------------------------------------");
                writer.flush();

                System.out.println("Thank you! Your complaint has been recorded.");
            }
            catch (IOException e) {
                System.out.println("Error reading complaint file: " + e.getMessage());
            }
        }
        else {
            System.out.println("No student found with ID: " + sid);
        }
        try {
            System.out.println("oyy"+fileName);
            File f=new File(fileName);
            FileReader fr = new FileReader(f);

            String insertQuery = "INSERT INTO Complaints (Student_id, Complaint_text) VALUES (?, ?)";
            try (
                    PreparedStatement ps = connect.prepareStatement(insertQuery)) {
                ps.setInt(1, sid);
                ps.setCharacterStream(2, fr);
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Complaint from file inserted successfully.");
                } else {
                    System.out.println("Failed to insert complaint from file.");
                }
            }

        }  catch (SQLException e) {
            System.out.println("Database error inserting complaint: " + e.getMessage());
        }
    }

}

