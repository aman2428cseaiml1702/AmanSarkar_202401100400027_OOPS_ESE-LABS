package com.example.TeacherApplication.Service;

import com.example.TeacherApplication.Entity.Teacher;
import com.example.TeacherApplication.Repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class TeacherService {
    @Autowired
    TeacherRepository teacherRepository;

    public Teacher addTeacher(Teacher teacher) {
       return teacherRepository.save(teacher);
    }

//    public Teacher getTeacherByName(String name){
//        return teacherRepository.findTeacherByName(name);
//    }
    public Teacher getTeacherByName(String name) {
        return teacherRepository.findByName(name);
    }
    public Teacher updateTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Integer id) {
        teacherRepository.deleteById(id);

    }

}
