package com.codingshuttle.youtube.hospitalManagement.repository;

import com.codingshuttle.youtube.hospitalManagement.entity.Patient;
import com.codingshuttle.youtube.hospitalManagement.entity.type.BloodGroupType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository  extends JpaRepository<Patient,Long> {
    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String mail);

    List<Patient> findByBirthDateBetween(LocalDate birthDate, LocalDate birthDate1);

    List<Patient> findByNameContaining(String name);
@Query("SELECT p from Patient  p where p.bloodGroup=?1")
    List<Patient>findByBloodGroup (@Param("bloodGroup") BloodGroupType bloodGroup);

@Query(value = "select * from patient",nativeQuery = true)
Page<Patient> findAllPatient(Pageable pageable);


//    Patient findByEmail(String mail);

}
