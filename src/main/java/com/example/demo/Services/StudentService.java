package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Modal.Student;
import com.example.demo.Repository.StudentRepository;

@Service 
public class StudentService {
    
    private StudentRepository studentRepo;
    
    public StudentService(StudentRepository studentRepo){
        this.studentRepo=studentRepo;
    }
    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Student getStudentById(Long id)
    {
        return studentRepo.findById(id)
        .orElseThrow(() -> new RuntimeException("Student not found"));
    }
    public Student createStudent(Student student)
    {
        return studentRepo.save(student);
    }
    public Student updateStudent(Long id,Student student)
    {
        student.setId(id);
        return studentRepo.save(student);
    }
     public void DeleteStudent(Long id)
    {
        studentRepo.deleteById(id);
    }
    public void DeleteAllStudent()
    {
        studentRepo.deleteAll();
    }
}