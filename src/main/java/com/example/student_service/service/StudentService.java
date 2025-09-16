package com.example.student_service.service;

import com.example.student_service.dto.StudentRequestDto;
import com.example.student_service.entity.Student;
import com.example.student_service.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public Student createStudent(StudentRequestDto dto){
        Student student = new Student();

        student.setStudentName(dto.getStudentName());
        student.setMarks(dto.getMarks());
        student.setAddress(dto.getAddress());

        return studentRepo.save(student);

    }

    public List<Student> getAllStudent(){
        return studentRepo.findAll();
    }

    public Student getStudentByID(int studentID){
        System.out.println("Ok"+studentID);
        return studentRepo.findById(studentID).get();
    }

    public Student updateStudent(StudentRequestDto dto, int studentID){
        Student findStudent = studentRepo.findById(studentID).get();
            findStudent.setStudentName(dto.getStudentName());
            findStudent.setAddress(dto.getAddress());
            findStudent.setMarks(dto.getMarks());
            return studentRepo.save(findStudent);

    }

    public void deleteStudent(int studentID){
        try {
            studentRepo.deleteById(studentID);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
