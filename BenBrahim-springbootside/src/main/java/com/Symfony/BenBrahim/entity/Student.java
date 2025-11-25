package com.Symfony.BenBrahim.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "First name is required")
    @Size(min = 2)
    private String name;
    @NotBlank(message = "Last name is required")
    @Size(min = 2)
    private String familyName;
    @NotNull(message = "Birth date is required")
    private LocalDate bornDate;

    public int getAge() {
        return LocalDate.now().getYear() - bornDate.getYear();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "First name is required") @Size(min = 2) String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "First name is required") @Size(min = 2) String name) {
        this.name = name;
    }

    public @NotBlank(message = "Last name is required") @Size(min = 2) String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(@NotBlank(message = "Last name is required") @Size(min = 2) String familyName) {
        this.familyName = familyName;
    }

    public @NotNull(message = "Birth date is required") LocalDate getBornDate() {
        return bornDate;
    }

    public void setBornDate(@NotNull(message = "Birth date is required") LocalDate bornDate) {
        this.bornDate = bornDate;
    }
}