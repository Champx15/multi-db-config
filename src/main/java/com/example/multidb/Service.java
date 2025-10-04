package com.example.multidb;

import com.example.multidb.Repo.course.CourseRepo;
import com.example.multidb.Repo.student.StudentRepo;
import com.example.multidb.model.course.Course;
import com.example.multidb.model.student.Student;
import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private StudentRepo sRepo;
    @Autowired
    private CourseRepo cRepo;

   public Student insertStudent(Student student){
       return sRepo.save(student);
   }
   public Course insertCourse(Course course){
       return cRepo.save(course);
   }

}
