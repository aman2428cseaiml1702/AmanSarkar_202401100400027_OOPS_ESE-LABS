package com.example.TeacherApplication.Controller;
import com.example.TeacherApplication.Entity.Teacher;
import com.example.TeacherApplication.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher/v1")
public class TeacherController {

    private final TeacherService teacherService;

    @Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/addteacher")
    public ResponseEntity<Teacher> addTeacher(@RequestBody Teacher teacher) {
        Teacher savedTeacher = teacherService.addTeacher(teacher);
        return ResponseEntity.ok(savedTeacher);
    }
//    @GetMapping("/getTeacher/{teacherName}")
//    public ResponseEntity<Teacher> getTeacherByName(@RequestParam("teacherName")String name){
//      final Teacher teacherByName =   teacherService.getTeacherByName(name);
//      return ResponseEntity.ok(teacherByName);
//
//    }
    @GetMapping("/getteacher/{name}")
    public ResponseEntity<Teacher> getTeacherByName(@PathVariable String name) {
        Teacher teacher = teacherService.getTeacherByName(name);
        return ResponseEntity.ok(teacher);
    }

    @PutMapping("/updateteacher")
    public ResponseEntity<Teacher> updateTeacher(@RequestBody Teacher teacher) {
        Teacher updatedTeacher = teacherService.updateTeacher(teacher);
        return ResponseEntity.ok(updatedTeacher);
    }

    @DeleteMapping("/deleteteacher/{id}")
    public ResponseEntity<Teacher> getTeacherByName(@PathVariable("id") Integer id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.ok().build();
    }

}

