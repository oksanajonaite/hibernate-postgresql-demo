package model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // klase reprezintuos duomenu bazes lentele
@Table(name = "darbuotojai") // lenteles papildomus duomenis, pvz - pavadinima
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee implements Persistable {

    @Id // tai yra primaty key, pirminio rakto anotacija
    @GeneratedValue(strategy = GenerationType.IDENTITY) // SERIAL / AUTO_increment
    private Long id;

    @Column(nullable = false) // not null anotacija, negali buti tuscias
    private String fullName;

    @Column(unique = true) // leis tik unikalias reiksmes tame stulpelyje
    private String email;

    private Integer age;

    public Employee(String fullName, String email, Integer age) {
        this.fullName = fullName;
        this.email = email;
        this.age = age;
    }
}
