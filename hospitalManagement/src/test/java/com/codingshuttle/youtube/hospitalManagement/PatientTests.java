package com.codingshuttle.youtube.hospitalManagement;

import com.codingshuttle.youtube.hospitalManagement.entity.Patient;
import com.codingshuttle.youtube.hospitalManagement.entity.type.BloodGroupType;
import com.codingshuttle.youtube.hospitalManagement.repository.PatientRepository;
import com.codingshuttle.youtube.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@SpringBootTest
public class PatientTests {
    @Autowired
    private  PatientRepository  patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository()  {
        List<Patient>patientList= patientRepository.findAll();
        System.out.println(patientList);

//        Patient p1 = new Patient();
//        patientRepository.save(p1);


    }

    @Test
    public  void testTransactionMethod(){
//        Patient patient = patientService.getPatientById(1l);
//        System.out.println(patient);

//        Patient patient = patientRepository.findByName("Diya Patel");
//        System.out.println(patient);

//          Patient patient = patientRepository.findByEmail("dishant.verma@example.com");
//        System.out.println(patient);

//        List<Patient> patientList=patientRepository.findByBirthDateOrEmail(LocalDate.of(1988,3,15),"kabir.singh@example.com");
//        for(Patient patient:patientList){
//            System.out.println(patient);

//        List<Patient>patientList=patientRepository.findByBirthDateBetween(LocalDate.of(1992,12,1),LocalDate.of(1995,8,20));
//        List<Patient>patientList=patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
Page<Patient> patientList=patientRepository.findAllPatient(PageRequest.of(1,2));
        for(Patient patient:patientList){
    System.out.println(patient);

        }
    }
}
