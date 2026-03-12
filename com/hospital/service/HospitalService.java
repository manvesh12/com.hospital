package com.hospital.service;
import com.hospital.patient.Patient;
import java.io.*;
import java.util.Scanner;
public class HospitalService{
    File file = new File("Patients.txt");
    
    public HospitalService() {
        if(file.exists()){
            System.out.println("File already exists");
        }else{
            try {
                file.createNewFile();
                System.out.println("File created Succesfully");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void addPatient(Patient p ) throws IOException{
        FileWriter writer = new FileWriter("Patients.txt",true);
        writer.write(
            "Patient Name: "+ p.getPName() + "\n" +
            "Patient Id: "+ p.getPID() + "\n" +
            "Patient Age: "+ p.getPAge() + "\n" +
            "Disease: "+ p.getDisease() + "\n"
        );
        writer.close();
    }

    public void searchPatient(int patientId) throws IOException{
        FileReader reader = new FileReader("patients.txt");
        Scanner sc = new Scanner(reader);
        while(sc.hasNextLine()){
            String Line = sc.nextLine();
            if(Line.contains(String.valueOf(patientId))){
                System.out.println(Line);
            }else{
                System.out.println("patient Not Found");
            }
        }
        sc.close();
    }

    public void displayPatients() throws IOException{
        FileReader reader = new FileReader("patients.txt");
        Scanner sc = new Scanner(reader);
        while(sc.hasNextLine()){
            String Line = sc.nextLine();
            System.out.println(Line);
        }
        sc.close();
    }
}