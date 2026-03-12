package com.hospital.patient;
public class Patient {
   
        int patientId;
        String patientName;
        int patientAge;
        String disease;
        public Patient(int patientId,String patientName,int patientAge,String disease)
{
    this.patientId = patientId;
    this.patientName = patientName;
    this.patientAge = patientAge;
    this.disease = disease;
}  
public int getPID(){
    return patientId;
}
public void setPID(int patientId){
    this.patientId = patientId;
}
public String getPName(){
    return patientName;
}
public void setPName(String patientName){
    this.patientName = patientName;
}
public int getPAge(){
    return patientAge;
}
public void setPAge(int patientAge){
    this.patientAge = patientAge;
}
public String getDisease(){
    return disease;
}
public void setDisease(String disease){
    this.disease = disease;
}
   public void displayPatientDetails(){
    System.out.println("Patient Name: "+ patientName);
    System.out.println("Patient Id: "+ patientId);
    System.out.println("Patient Age: "+ patientAge);
    System.out.println("Disease: "+ disease);
   }

}
