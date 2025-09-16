package com.example.student_service.controller;

import com.example.student_service.dto.StudentRequestDto;
import com.example.student_service.entity.Student;
import com.example.student_service.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public Student createStudent(@RequestBody StudentRequestDto dto){
        return studentService.createStudent(dto);
    }

    @GetMapping("/allstudent")
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }

    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable int studentId){
        return studentService.getStudentByID(studentId);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@RequestBody StudentRequestDto dto, @PathVariable int id){
        return studentService.updateStudent(dto, id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id){
        studentService.deleteStudent(id);
        return "Delete successfull";
    }
}
