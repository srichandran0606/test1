package model;

public class Patient {
	 private int patientId;
	    private String name;
	    private int age;
	    private String disease;
	    private String doctorName;

	    public Patient(int patientId, String name, int age, String disease, String doctorName) {
	        this.patientId = patientId;
	        this.name = name;
	        this.age = age;
	        this.disease = disease;
	        this.doctorName = doctorName;
	    }

	    public int getPatientId() {
	        return patientId;
	    }

	    public String getName() {
	        return name;
	    }

	    public int getAge() {
	        return age;
	    }

	    public String getDisease() {
	        return disease;
	    }

	    public String getDoctorName() {
	        return doctorName;
	    }
	}
	
	   


