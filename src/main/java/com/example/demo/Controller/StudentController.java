package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Modal.Student;
import com.example.demo.Services.StudentService;
//the demo file add this
@RestController 
public class StudentController {
    private StudentService studentservice;
    public StudentController(StudentService studentService){
        this.studentservice=studentService;
    }

    @GetMapping ("/students")
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok(studentservice.getAllStudents());
    }
    @GetMapping ("/students/{id}")
        public ResponseEntity<Student>getStudentById(@PathVariable Long id)
        {
              return ResponseEntity.ok(studentservice.getStudentById(id));
        }
        @PostMapping ("/students") 
        public ResponseEntity<Student>createStudent(@RequestBody Student student)
            {
                return ResponseEntity.ok(studentservice.createStudent(student));
            }

        @PutMapping ("/students/{id}")
        public ResponseEntity<Student>updateStudent(@PathVariable Long id,@RequestBody Student student)
        {
              return ResponseEntity.ok(studentservice.updateStudent(id,student));
        }

        @DeleteMapping ("/students/{id}")
        public ResponseEntity<Student>deleteStudent(@PathVariable Long id)
        {
           studentservice.DeleteStudent(id);
         return ResponseEntity.ok().build();
        }

                @DeleteMapping ("/students")
                public ResponseEntity<Void>deleteAllStudent()
                {
                    studentservice.DeleteAllStudent();
                    return ResponseEntity.ok().build();
                }

}
