package com.example.student_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDto {
    private String studentName;
    private String address;
    private int marks;

    public String getStudentName() {
        return studentName;
    }

    public String getAddress() {
        return address;
    }

    public int getMarks() {
        return marks;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
