package com.example.TeacherApplication.Repository;

import com.example.TeacherApplication.Entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

//public interface TeacherRepository extends JpaRepository<Teacher,Integer> {
//    public  Teacher findTeacherByName(String name);
//
//}

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Teacher findByName(String name);
}

