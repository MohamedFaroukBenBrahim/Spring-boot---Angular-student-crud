package com.Symfony.BenBrahim.repository;

import com.Symfony.BenBrahim.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {}