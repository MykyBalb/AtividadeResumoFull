package com.simulado.saep.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "aluno")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;
    @Column(name = "nome",length = 100)
    private String name;
    @Column(name = "idade", length = 3)
    private int age;
    @Column(name = "email", nullable = false, length = 255)
    private String email;
    @Column(name =  "matricula-ativa")
    private boolean isRegistered = true;
}
