package com.example.multidb.Repo.student;

import com.example.multidb.model.student.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {
}
