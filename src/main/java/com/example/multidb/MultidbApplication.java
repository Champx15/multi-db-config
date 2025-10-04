package com.example.multidb;

import com.example.multidb.model.course.Course;
import com.example.multidb.model.student.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class MultidbApplication {

	public static void main(String[] args) {
        ConfigurableApplicationContext container = SpringApplication.run(MultidbApplication.class, args);
        Service bean = container.getBean(Service.class);
        System.out.println(bean.insertStudent(new Student("Champ")));
        System.out.println(bean.insertCourse(new Course(4,"DSA")));



    }

}
