package School;

import java.sql.*;
import java.util.*;
import School.Admin;


public class Admission {
    Scanner scanner = new Scanner(System.in);
    StringQueue questions =new StringQueue(5);
    StringQueue option =new StringQueue(25);
    ArrayList<String> ans= new ArrayList<>(5);
    String db_url = "jdbc:mysql://localhost:3306/school_20";
    String db_user = "root";
    String db_password = "";
    Connection connect = DriverManager.getConnection(db_url, db_user, db_password);
    Statement state = connect.createStatement();


    public Admission() throws Exception {
    }


    void takeAdmission() throws Exception {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Grade: ");
        String grade = scanner.nextLine();

        questions.enqueue("1.What is H₂O commonly known as ? ");
        questions.enqueue("2.Which is the smallest prime number ? ");
        questions.enqueue("3.Which is the Area of Triangle ? ");
        questions.enqueue("4.Which organelle is known as the “Powerhouse of the Cell ? ");
        questions.enqueue("5.Which Mughal emperor built the Red Fort in Delhi ? ");

        option.enqueue("A.Oxygen");
        option.enqueue("B.Salt");
        option.enqueue("C.Nitrogen");
        option.enqueue("D.Water ");

        option.display();

        option.enqueue("A.1");
        option.enqueue("B.2");
        option.enqueue("C.3");
        option.enqueue("D.4");

        option.enqueue("A. 3.14 x R x R  ");
        option.enqueue("B. A x A ");
        option.enqueue("C.1/2 x BASE x HEIGHT");
        option.enqueue("D.2 x BASE x HEIGHT");

        option.enqueue("A.Nucleus");
        option.enqueue("B.Ribosome");
        option.enqueue("C.Mitochondria ");
        option.enqueue("D.Golgi body");

        option.enqueue("A.Isaac Newton");
        option.enqueue("B.Akbar");
        option.enqueue("C.Babur");
        option.enqueue("D.Shah Jahan ");

        ans.add("D");
        ans.add("B");
        ans.add("C");
        ans.add("C");
        ans.add("D");

        System.out.println("\n--- Admission Test ---");
        int score = 0;
        System.out.println("Student Name :"+name);
        System.out.println("Student Age :"+age);
        System.out.println("Student Grade :"+grade);
        System.out.println("--- 5 MCQs Contains 1 Mark each ---");
        System.out.println("Choose option Only !");
        for (int i = 0; i < 5; i++) {
            System.out.println(questions.dequeue());
            for (int j = 1; j < 5 ; j++) {
                System.out.println(option.dequeue());
            }
            System.out.print("Your ans:");
            String answer=scanner.next().toUpperCase();
            if (ans.get(i).equals(answer)){
                score++;
            }
        }
        System.out.println("Test Completed. You scored " + score + "/" + 10);
        processAdmission(name ,score);
    }

     void processAdmission(String name ,int score ) throws Exception {
        if (score >= 3) {
            System.out.println("Admission Granted to " + name);
            System.out.println("Please fill this Form");
            //addStudentDetails();

        }
        else {
            System.out.println("Admission Denied to " + name + " !!! Score too low !!!");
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
                        || (MM == 2 && DD >= 1 && DD <= 29 && YYYY % 4 == 0)) && (YYYY > 2000 && YYYY < 2020)) {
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
            System.out.print("Mobile number : ");
            mobile = scanner.next();
            scanner.nextLine();
            if (mobile.length() == 10 &&
                    mobile.matches("[0-9]+") &&
                    (mobile.startsWith("9") || mobile.startsWith("8") || mobile.startsWith("7"))) {
                break;
            } else {
                System.out.print("Enter a valid Mobile NO (Contains 10 digit only) : ");
            }
        } while (true);

        int Standard = 0;
        do {
            System.out.print("Standard : ");
            Standard = scanner.nextInt();
            if (Standard == 5 || Standard == 6 || Standard == 6 || Standard == 7 || Standard == 8 || Standard == 9 || Standard == 10) {
                break;
            } else {
                System.out.println("Enter a valid Standard 5-10 : ");
            }
        } while (true);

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



}
