package School;

import java.sql.*;
import java.util.*;

public class Admin {
    Scanner scanner = new Scanner(System.in);
    Boolean flag = true;

    Admission add_object = new Admission();
    StringQueue Option =new StringQueue(15);

    String db_url = "jdbc:mysql://localhost:3306/school_20";
    String db_user = "root";
    String db_password = "";
    Connection connect = DriverManager.getConnection(db_url, db_user, db_password);
    Statement state = connect.createStatement();

    public Admin() throws Exception {
        Option.enqueue("\n******************************");
        Option.enqueue("🔐 Welcome Admin");
        Option.enqueue("  1. Add Teacher");
        Option.enqueue("  2. View Teacher Details");
        Option.enqueue("  3. Add Student");
        Option.enqueue("  4. View Student Details");
        Option.enqueue("  5. View Class Marksheet");
        Option.enqueue("  6. View Parent Details");
        Option.enqueue("  7. View Fees Details");
        Option.enqueue("  8. Add Admission");
        Option.enqueue("  9. Cancel Admission");
        Option.enqueue("  0. Exit");
    }

    // ------------------------- ADMIN MENU (Classic switch-case) -------------------------
    void Show_Admin() throws Exception {
        do {
            // Display Menu
            Option.display();

            int choice = 0;

            // Taking input safely with validation
            while (true) {
                try {
                    System.out.print("Enter your choice: ");
                    choice = scanner.nextInt();   // Read choice
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a valid number.");
                    scanner.next(); // Clear buffer
                }
            }

            // Menu actions
            switch (choice) {
                case 1:
                    addTeacher();
                    break;

                case 2:
                    showTeacherDetails();
                    break;

                case 3:
                    addStudentDetails();
                    break;

                case 4:
                    int searchID;
                    while (true) {
                        try {
                            System.out.println("Enter 0 to view ALL Students.");
                            System.out.print("Enter a specific Student ID: ");
                            searchID = scanner.nextInt();

                            if (searchID == 0) {
                                allStudentDetails();
                                break;
                            } else if (searchID > 0) {
                                showStudentDetails(searchID);
                                break;
                            } else {
                                System.out.println("Student ID must be greater than 0.");
                            }
                        } catch (Exception e) {
                            System.out.println("Invalid input! Please enter a numeric Student ID.");
                            scanner.nextLine();  // Clear buffer
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Class (5-10) to view Marksheet: ");
                    int searchClass = scanner.nextInt();
                    showClassMarksheet(searchClass);
                    break;

                case 6:
                    System.out.print("Enter Student ID to view Parent Details: ");
                    int searchParent = scanner.nextInt();
                    showParentDetails(searchParent);
                    break;

                case 7:
                    showFeesDetails();
                    break;

                case 8:
                    add_object.takeAdmission();
                    break;

                case 9:
                    System.out.print("Enter Student ID to cancel admission: ");
                    int search_sid = scanner.nextInt();
                    canceladdmission(search_sid);
                    break;

                case 0:
                    flag = false;
                    System.out.println("\nExiting Admin Panel... Goodbye!\n");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.\n");
                    break;
            }
        } while (flag);
    }



    void addTeacher() throws SQLException {
        System.out.println("Enter details for Teacher  : ");
        System.out.print("First Name : ");
        String firstname = scanner.next();

        System.out.print("Second Name : ");
        String secondname = scanner.next();
        firstname = firstname.substring(0, 1).toUpperCase() + firstname.substring(1).toLowerCase();
        secondname = secondname.substring(0, 1).toUpperCase() + secondname.substring(1).toLowerCase();

        String name = (firstname.concat(" " + secondname));

        String subject = null;
        System.out.print("Select Subject : ");
        System.out.print("1.Maths : ");
        System.out.print("2.Science : ");
        System.out.print("3.S.S. : ");
        System.out.print("4.English : ");
        int Sub_no = -1;
        while (true) {
            System.out.print("Enter subject number (1-4): ");
            try {
                Sub_no = scanner.nextInt();

                if (Sub_no >= 1 && Sub_no <= 4) {
                    System.out.println("Valid input: " + Sub_no);
                    break;
                } else {
                    System.out.println("Invalid! Please enter a number between 1 and 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid! Only numbers are allowed.");
                scanner.nextLine(); // Clear the invalid input
            }
        }

        if (Sub_no == 1) {
            subject = "Maths";
        }
        if (Sub_no == 2) {
            subject = "Science";
        }
        if (Sub_no == 3) {
            subject = "S.S.";
        }
        if (Sub_no == 4) {
            subject = "English";
        }

        System.out.print("Enter Contact: ");
        String contact;
        while (true) {
            contact = scanner.next();

            if (contact.length() == 10 &&
                    contact.matches("[0-9]+") &&
                    (contact.startsWith("9") || contact.startsWith("8") || contact.startsWith("7"))) {
                break; // valid number
            } else {
                System.out.print("Invalid input! Enter a valid 10-digit mobile number starting with 9, 8, or 7: ");
            }
        }


        int salary = 0;
        while (true) {
            try {
                System.out.print("Enter Teacher Salary: ");
                salary = scanner.nextInt();

                if (salary > 0) { // validate positive salary
                    break;
                } else {
                    System.out.println("Invalid! Salary must be greater than 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numeric digits only.");
                scanner.nextLine(); // clear invalid input from buffer
            }
        }


        String insert = "INSERT INTO Teacher (Name, Subject, Contact, Salary)VALUES (?,?,?,?)";
        PreparedStatement pst = connect.prepareStatement(insert);
        pst.setString(1, name);
        pst.setString(2, subject);
        pst.setString(3, contact);
        pst.setInt(4, salary);
        pst.executeUpdate();

        System.out.println("Teacher added successfully.");
    }

    void showTeacherDetails() throws SQLException {
        String query = "SELECT * FROM Teacher";
        ResultSet result = state.executeQuery(query);

        System.out.println("\n---------------------- Teacher Details ----------------------");
        System.out.println("TID  |Name                |Subject        |Contact        |Salary    ");
        System.out.println("---------------------------------------------------------------------");

        while (result.next()) {
            String tid = result.getString(1);
            String name = result.getString(2);
            String subject = result.getString(3);
            String contact = result.getString(4);
            String salary = result.getString(5);

            System.out.print(tid);
            for (int i = tid.length(); i < 5; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(name);
            for (int i = name.length(); i < 20; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(subject);
            for (int i = subject.length(); i < 15; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(contact);
            for (int i = contact.length(); i < 15; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(salary);
            for (int i = salary.length(); i < 9; i++) System.out.print(" ");
            System.out.println();
        }
    }


    void addStudentDetails() throws Exception {
        String query = "SELECT MAX(Student_id) AS max_id FROM Student";
        ResultSet rs = state.executeQuery(query);
        int maxStudent = 0;
        if (rs.next()) {
            maxStudent= rs.getInt("max_id");
        }

        System.out.println("Enter details for Student  : ");
        System.out.print("First Name : ");
        String firstname = scanner.next();

        System.out.print("Second Name : ");
        String secondname = scanner.next();
        firstname = firstname.substring(0, 1).toUpperCase() + firstname.substring(1).toLowerCase();
        secondname = secondname.substring(0, 1).toUpperCase() + secondname.substring(1).toLowerCase();

        String Student_name = (firstname.concat(" " + secondname));

        String dob;
        int DD = 0, MM = 0, YYYY = 0;
        System.out.println("Enter DOB");
        while (true) {
            try {
                System.out.print("Date: ");
                DD = scanner.nextInt();

                System.out.print("Month: ");
                MM = scanner.nextInt();

                System.out.print("Year: ");
                YYYY = scanner.nextInt();

                if ((((MM == 1 || MM == 3 || MM == 5 || MM == 7 || MM == 8 || MM == 10 || MM == 12) && DD >= 1 && DD <= 31)
                        || ((MM == 4 || MM == 6 || MM == 9 || MM == 11) && DD >= 1 && DD <= 30)
                        || (MM == 2 && DD >= 1 && DD <= 28 && YYYY % 4 != 0)
                        || (MM == 2 && DD >= 1 && DD <= 29 && YYYY % 4 == 0)) && (YYYY > 2005 )) {
                    dob = DD + "-" + MM + "-" + YYYY;
                    break;

                }
                else {
                    System.out.println("Invalid date. Please enter a valid DOB.");
                }

            } catch (Exception e) {
                System.out.println("Please enter numeric values only.");
                scanner.nextLine();
            }
        }

        String gmail;
        do {
            System.out.print("Gmail : ");
            gmail = scanner.next();
            scanner.nextLine();
            if (gmail.endsWith("@gmail.com") && gmail.indexOf("@") > 3) {
                break;
            } else {
                System.out.print("Enter a valid Gmail (ends with @gmail.com): ");
            }
        } while (true);

        String mobile;
        do {
            System.out.print("Mobile number: ");
            mobile = scanner.next();

            if (mobile.length() == 10 &&
                    mobile.matches("[0-9]+") &&
                    (mobile.startsWith("9") || mobile.startsWith("8") || mobile.startsWith("7"))) {
                break; // valid mobile
            } else {
                System.out.print("Enter a valid 10-digit Mobile NO starting with 9, 8, or 7: ");
            }
        } while (true);


        int Standard = 0;
        while (true) {
            try {
                System.out.print("Standard (5-10): ");
                Standard = scanner.nextInt();

                if (Standard >= 5 && Standard <= 10) {
                    break;  // valid standard
                } else {
                    System.out.println("Invalid! Enter a standard between 5 and 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numeric digits only.");
                scanner.nextLine(); // clear invalid input
            }
        }


        int rollNumber = new Random().nextInt(99) + 10;

        String gender = null;
        int Gen_no = 0;
        System.out.println("1. Female");
        System.out.println("2. Male");

        while (true) {
            try {
                System.out.print("Select Gender (1 or 2): ");
                Gen_no = scanner.nextInt();

                if (Gen_no == 1) {
                    gender = "Female";
                    break;
                } else if (Gen_no == 2) {
                    gender = "Male";
                    break;
                } else {
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number (1 or 2).");
                scanner.nextLine();
            }
        }

        String insertQuery = "INSERT INTO Student (Name, Roll_no, DOB, Standard, Gender, Mobile, Gmail) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = connect.prepareStatement(insertQuery);
        pst.setString(1, Student_name);
        pst.setInt(2, rollNumber);
        pst.setString(3, dob);
        pst.setInt(4, Standard);
        pst.setString(5, gender);
        pst.setString(6, mobile);
        pst.setString(7, gmail);

        pst.executeUpdate();

        String feesQuery = "";
        if (Standard == 5 || Standard == 6) {
            feesQuery = "INSERT INTO Fees (Student_id, Remaining_fees, Paid, Total) VALUES(" + (maxStudent + 1) + ", 30000.0 , 0.0, 30000.0)";
        }

        if (Standard == 7 || Standard == 8) {
            feesQuery = "INSERT INTO Fees (Student_id, Remaining_fees, Paid, Total) VALUES(" + (maxStudent + 1) + ", 40000.0 , 0.0, 40000.0)";
        }

        if (Standard == 9 || Standard == 10) {
            feesQuery = "INSERT INTO Fees (Student_id, Remaining_fees, Paid, Total) VALUES(" + (maxStudent + 1) + ", 50000.0 , 0.0, 50000.0)";
        }
        state.execute(feesQuery);
        scanner.nextLine();

        System.out.print("Enter Parent Name: ");
        String parentName = scanner.nextLine().trim();


        System.out.print("Enter Parent Mobile NO: ");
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

        String parentQuery = "INSERT INTO Parents_details (Student_id, name, contact) VALUES (?, ?, ?)";
        PreparedStatement ps = connect.prepareStatement(parentQuery);
        ps.setInt(1, maxStudent + 1);
        ps.setString(2, parentName);
        ps.setString(3, parentMobile);

        int rows = ps.executeUpdate();

        System.out.println("Student added successfully.  ");
        System.out.println("  Student ID = "+(maxStudent+1));
    }

    void showStudentDetails(int SID) throws Exception {
        String select = "select * from Student where Student_id=" + SID;
        boolean found =false;

        ResultSet result = state.executeQuery(select);
        while (result.next()) {
            found=true;
            System.out.println("\n--- Student Details ---");
            System.out.println("Name : " + result.getString(2));
            System.out.println("Roll No : " + result.getString(3));
            System.out.println("DOB : " + result.getString(4));
            System.out.println("Grade : " + result.getString(5));
            System.out.println("Gender : " + result.getString(6));
            System.out.println("Phone : " + result.getString(7));
            System.out.println("Email : " + result.getString(8));
            System.out.println("-------------------------------------");
        }
        if (found==false){
            System.out.println("Invalid Student ID");
        }
    }


    void showClassMarksheet(int STD) throws Exception {
        boolean found = true;
        if (STD>4 && STD<11) {
            String select=" SELECT Student.Student_id, Student.Name, Student.Standard, Marksheet.ExamName, Marksheet.Maths, Marksheet.Science, Marksheet.SS, Marksheet.English, Marksheet.Total, Marksheet.Percentage, Marksheet.Result FROM Student JOIN Marksheet ON Student.Student_id = Marksheet.Student_id WHERE Student.Standard = "+STD;
            ResultSet rs = state.executeQuery(select);
            System.out.println("\n---------------------- Marksheet Details ----------------------");
            System.out.println("StudentID |Name                |Std |Exam Name       |Maths |Science|SS   |English|Total |Percentage|Result   ");
            System.out.println("----------------------------------------------------------------------------------------------------");
            while (rs.next()) {
                found = false;

                String studentId =rs.getString(1);
                String name = rs.getString(2);
                String std = rs.getString(3);
                String exam = rs.getString(4);
                String maths = rs.getString(5);
                String science = rs.getString(6);
                String ss = rs.getString(7);
                String english =rs.getString(8);
                String total = rs.getString(9);
                String percentage = rs.getString(10);
                String result = rs.getString(11);

                System.out.print(studentId);
                for (int i = studentId.length(); i < 9; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(name);
                for (int i = name.length(); i < 20; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(std);
                for (int i = std.length(); i < 4; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(exam);
                for (int i = exam.length(); i < 15; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(maths);
                for (int i = maths.length(); i < 6; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(science);
                for (int i = science.length(); i < 7; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(ss);
                for (int i = ss.length(); i < 5; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(english);
                for (int i = english.length(); i < 7; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(total);
                for (int i = total.length(); i < 6; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.print(percentage);
                for (int i = percentage.length(); i < 10; i++) System.out.print(" ");
                System.out.print("| ");

                System.out.println(result);
            }
        }
        else {
            System.out.println("NO Such Class Exists ");
        }
        if (found) {
            System.out.println("No marks available for Standard " + STD);
        }
    }


    void showParentDetails(int searchParent) throws SQLException {
        boolean check=false;
        String query = "SELECT Student.Name AS StudentName, Student.Roll_no AS RollNo, " +
                "Parents_Details.Name AS ParentName, Parents_Details.Contact AS ParentContact " +
                "FROM Student " +
                "JOIN Parents_Details ON Student.Student_id = Parents_Details.Student_id " +
                "WHERE Student.Student_id = " + searchParent;

        ResultSet rs = state.executeQuery(query);
        while (rs.next()) {
            check=true;
            System.out.println("Student Name   : " + rs.getString("StudentName"));
            System.out.println("Roll Number    : " + rs.getString("RollNo"));
            System.out.println("Parent Name    : " + rs.getString("ParentName"));
            System.out.println("Parent Contact : " + rs.getString("ParentContact"));
            System.out.println("------------------------------------------");
        }
        if (check==false){
            System.out.println("Invalid Student ID");
        }
    }

    void showFeesDetails() throws SQLException {
        String query = "SELECT s.Name AS StudentName, " +
                "s.Roll_No AS RollNo, " +
                "s.Standard AS STD, " +
                "f.Remaining_fees AS RemainingFees, " +
                "f.Paid AS PaidFee, " +
                "f.Total AS TotalFees " +
                "FROM Student s " +
                "JOIN Fees f ON s.Student_id = f.Student_id";

        ResultSet result = state.executeQuery(query);
        System.out.println("StudentName         | RollNo | STD | RemainingFees | PaidFee | TotalFees");
        System.out.println("-------------------------------------------------------------------");


        while (result.next()) {
            String studentId =result.getString(1);
            String name = result.getString(2);
            String std = result.getString(3);
            String RemainingFees =  result.getString("RemainingFees");
            String PaidFee =  result.getString("PaidFee");
            String TotalFees =  result.getString("TotalFees");


            System.out.print(studentId);
            for (int i = studentId.length(); i < 20; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(name);
            for (int i = name.length(); i < 7; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(std);
            for (int i = std.length(); i < 5; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(RemainingFees);
            for (int i = RemainingFees.length(); i < 12; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(PaidFee);
            for (int i = PaidFee.length(); i < 7; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(TotalFees);
            System.out.println();
        }
    }



    void canceladdmission(int sid) throws Exception {
        showStudentDetails(sid);
        System.out.println("Confirm 1.Yesss 2.No ");
        int confirm = scanner.nextInt();
        if (confirm == 1) {
            String Del1 = "DELETE FROM Marksheet WHERE Student_id =" + sid;
            String Del2 = "DELETE FROM Fees WHERE Student_id =" + sid;
            String Del3 = "DELETE FROM Parents_Details WHERE Student_id =" + sid;
            String Del4 = "DELETE FROM Student WHERE Student_id =" + sid;
            state.execute(Del1);
            state.execute(Del2);
            state.execute(Del3);
            boolean row =state.execute(Del4);
            if (row){
                System.out.println("Admission is Cancel ");
            }
        } else {
            System.out.println("Admission is not cancel ");
        }

    }

    void allStudentDetails() throws Exception {
        String selectAll = "SELECT * FROM Student";
        ResultSet result = state.executeQuery(selectAll);

        System.out.println("\n---------------------- Student Details ----------------------");
        System.out.println("Name             |Student ID|Roll No| DOB        |Grade| Gender | Phone        | Email");
        System.out.println("------------------------------------------------------------------------------------");

        while (result.next()) {
            String studentId = result.getString(1);  // Student_id at index 1
            String name = result.getString(2);
            String roll = result.getString(3);
            String dob = result.getString(4);
            String grade = result.getString(5);
            String gender = result.getString(6);
            String phone = result.getString(7);
            String email = result.getString(8);

            System.out.print(name);
            for (int i = name.length(); i < 17; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(studentId);
            for (int i = studentId.length(); i < 8; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(roll);
            for (int i = roll.length(); i < 5; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(dob);
            for (int i = dob.length(); i < 12; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(grade);
            for (int i = grade.length(); i < 5; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(gender);
            for (int i = gender.length(); i < 6; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.print(phone);
            for (int i = phone.length(); i < 12; i++) System.out.print(" ");
            System.out.print("| ");

            System.out.println(email);
        }
    }



}
