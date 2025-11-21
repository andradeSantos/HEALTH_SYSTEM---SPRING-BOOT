package com.dev.healthysystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table (name = "pacient")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pacient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_pacient")
    private long id;

    @Column (name = "pacient_name")
    private String pacientName;

    @Column (name = "pacient_gender")
    private String pacientGender;

    @Column (name = "pacient_birthday")
    private LocalDate pacientBirthday;

    @Column (name = "pacient_contact")
    private String pacientContact;

    @Column (name = "pacient_address")
    private String pacientAddress;
    
    @Column (name = "pacient_historic")
    private String pacienthistoric;
}
