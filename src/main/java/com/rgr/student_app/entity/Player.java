package com.rgr.student_app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String club;      // Клуб
    private String position;  // Амплуа
    private String name;      // Ім'я
    private String last_name; // Прізвище
}