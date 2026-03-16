package main;
import dao.PatientDAO;
import model.Patient;


public class MainApp {

	public static void main(String[] args) {
		 PatientDAO dao = new PatientDAO();

	        Patient p1 = new Patient(101, "Ravi", 35, "Fever", "Dr. Kumar");
	        Patient p2 = new Patient(102, "Meena", 28, "Cold", "Dr. Priya");

	        dao.addPatient(p1);
	        dao.addPatient(p2);

	        System.out.println("\nPatient List\n");

	        dao.viewPatients();

	}

}
