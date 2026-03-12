package com.hospital.main;

import java.util.Scanner;
import com.hospital.patient.Patient;
import com.hospital.service.HospitalService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        while(true){

            System.out.println("\n1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try{

                if(choice == 1){

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    Patient p = new Patient(id, name, age, disease);

                    service.addPatient(p);
                }

                else if(choice == 2){
                    service.displayPatients();
                }

                else if(choice == 3){
                    System.out.print("Enter Patient ID to search: ");
                    int id = sc.nextInt();
                    service.searchPatient(id);
                }

                else if(choice == 4){
                    System.out.println("Program Ended");
                    break;
                }

                else{
                    System.out.println("Invalid choice");
                }

            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }

        sc.close();
    }
}