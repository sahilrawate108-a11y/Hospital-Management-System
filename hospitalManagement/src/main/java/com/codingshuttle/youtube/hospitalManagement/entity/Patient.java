package com.codingshuttle.youtube.hospitalManagement.entity;

import com.codingshuttle.youtube.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@ToString
@Getter
@Setter
public class Patient {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String name;
    @ToString.Exclude
    private LocalDate birthDate;
    @Column(unique = true,nullable = false)
    private String email;
    private String gender;
    @CreationTimestamp
  @Column(updatable = false)
    private LocalDate createdAt;
    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

}
