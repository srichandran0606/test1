package dao;
import db.DBConnection;
import model.Patient;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {
	 Connection con = DBConnection.getConnection();

	    // Insert Patient
	    public void addPatient(Patient p) {

	        try {

	            String query = "INSERT INTO patient VALUES (?,?,?,?,?)";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, p.getPatientId());
	            ps.setString(2, p.getName());
	            ps.setInt(3, p.getAge());
	            ps.setString(4, p.getDisease());
	            ps.setString(5, p.getDoctorName());

	            ps.executeUpdate();

	            System.out.println("Patient Added Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // View Patients
	    public void viewPatients() {

	        try {

	            String query = "SELECT * FROM patient";

	            PreparedStatement ps = con.prepareStatement(query);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                System.out.println(
	                        rs.getInt("patient_id") + " "
	                        + rs.getString("name") + " "
	                        + rs.getInt("age") + " "
	                        + rs.getString("disease") + " "
	                        + rs.getString("doctor_name"));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
	