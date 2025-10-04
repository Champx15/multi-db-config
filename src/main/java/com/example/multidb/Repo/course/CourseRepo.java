package com.example.multidb.Repo.course;

import com.example.multidb.model.course.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course,Long> {
}
