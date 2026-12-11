package practice;


import java.sql.*;
import java.util.Scanner;

public class HospitalMangeProje {
	static String url = "jdbc:mysql://localhost:3306/HospitalManageProject?useSSL=false";
    static String user = "root";
    static String password = "8591";

    static Connection con;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            con = DriverManager.getConnection(url , user, password);
            System.out.println("Connected to database.");

            int choice;

            do {
                System.out.println("\n=== Hospital Management ===");
                System.out.println("1. Add patient");
                System.out.println("2. Show patients");
                System.out.println("3. Add doctor");
                System.out.println("4. Show doctors");
                System.out.println("5. Book appointment");
                System.out.println("6. Show appointments");
                System.out.println("7. Create bill");
                System.out.println("8. Show bills");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                choice = input.nextInt();
                input.nextLine();

                if (choice == 1) addPatient();
                else if (choice == 2) showPatients();
                else if (choice == 3) addDoctor();
                else if (choice == 4) showDoctors();
                else if (choice == 5) bookAppointment();
                else if (choice == 6) showAppointments();
                else if (choice == 7) createBill();
                else if (choice == 8) showBills();
                else if (choice != 0) System.out.println("Invalid choice.");

            } while (choice != 0);

            con.close();
            input.close();
            System.out.println("Program ended.");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void addPatient() throws SQLException {
    	
    	System.out.print("Patient ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Patient name: ");
        String name = input.nextLine();

        System.out.print("Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Phone: ");
        String phone = input.nextLine();
        
        
       
        
        

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Patient (name, age, phone) VALUES (?, ?, ?)");
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, phone);
        ps.executeUpdate();

        System.out.println("Patient added.");
        ps.close();
    }

    static void showPatients() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Patient");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("phone"));
        }

        rs.close();
        st.close();
    }

    static void addDoctor() throws SQLException {
        System.out.print("Doctor name: ");
        String name = input.nextLine();

        System.out.print("Specialization: ");
        String specialization = input.nextLine();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Doctor (name, specialization) VALUES (?, ?)");
        ps.setString(1, name);
        ps.setString(2, specialization);
        ps.executeUpdate();

        System.out.println("Doctor added.");
        ps.close();
    }

    static void showDoctors() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Doctor");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("specialization"));
        }

        rs.close();
        st.close();
    }

    static void bookAppointment() throws SQLException {
        System.out.print("Patient ID: ");
        int patientId = input.nextInt();

        System.out.print("Doctor ID: ");
        int doctorId = input.nextInt();
        input.nextLine();

        System.out.print("Appointment date and time: ");
        String date = input.nextLine();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Appointment (patient_id, doctor_id, appointment_date) " +
                "VALUES (?, ?, ?)");
        ps.setInt(1, patientId);
        ps.setInt(2, doctorId);
        ps.setString(3, date);
        ps.executeUpdate();

        System.out.println("Appointment booked.");
        ps.close();
    }

    static void showAppointments() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Appointment");

        while (rs.next()) {
            System.out.println(
                    "Appointment " + rs.getInt("id") +
                    " | Patient ID: " + rs.getInt("patient_id") +
                    " | Doctor ID: " + rs.getInt("doctor_id") +
                    " | Date: " + rs.getString("appointment_date");
        }

        rs.close();
        st.close();
    }

    static void createBill() throws SQLException {
        System.out.print("Appointment ID: ");
        int appointmentId = input.nextInt();

        System.out.print("Consultation fee: ");
        double fee = input.nextDouble();

        System.out.print("Medicine charges: ");
        double medicine = input.nextDouble();

        double total = fee + medicine;

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Billing (appointment_id, fee, medicine, total) " +
                "VALUES (?, ?, ?, ?)");
        ps.setInt(1, appointmentId);
        ps.setDouble(2, fee);
        ps.setDouble(3, medicine);
        ps.setDouble(4, total);
        ps.executeUpdate();

        System.out.println("Bill created. Total: " + total);
        ps.close();
        input.nextLine();
    }

    static void showBills() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Billing");

        while (rs.next()) {
            System.out.println(
                    "Bill " + rs.getInt("id") +
                    " | Appointment ID: " + rs.getInt("appointment_id") +
                    " | Fee: " + rs.getDouble("fee") +
                    " | Medicine: " + rs.getDouble("medicine") +
                    " | Total: " + rs.getDouble("total"));
        }

        rs.close();
        st.close();
    }
}

