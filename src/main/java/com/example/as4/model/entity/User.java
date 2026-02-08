package com.example.as4.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;

      @Column(nullable = false)
      private String firstName;
      @Column(nullable = false)
      private String LastName;
      @Column(nullable = false, unique = true)
      private String email;
      private int age;
}