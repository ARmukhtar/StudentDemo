package com.Assignment.AssignmentDemo.controller;

import com.Assignment.AssignmentDemo.model.StudentModel;
import com.Assignment.AssignmentDemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student/")
public class StudentController {
    
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("newstudent")
    public StudentModel createStudent(@RequestBody StudentModel studentobject){
        return studentService.newStudent(studentobject);
    }
    @PostMapping("addmanystudent")
    public List<StudentModel> createStudents(@RequestBody List<StudentModel> studentobjects){
        return studentService.newStudents(studentobjects);
    }
    @GetMapping("allstudent")
    public List<StudentModel> allstudent(){
        return studentService.allStudent();
    }
    @GetMapping("single/{id}")
    public ResponseEntity<?> getStudent(@PathVariable int id){
        StudentModel studentModel = studentService.getStudent(id);
        return  new ResponseEntity<>(studentModel, HttpStatus.FOUND);
    }
    @DeleteMapping("removestudent/{id}")
public String removeStudent(@PathVariable int id){
        return studentService.removeStudent(id);
    }

    @PostMapping("editstudent/{id}")
    public StudentModel editStudent(@PathVariable int id, @RequestBody StudentModel studentModel){
        return studentService.editStudent(id,studentModel);

    }

    @GetMapping("studentbydeptment")
    public List<StudentModel> studentByDept(@RequestParam String dept){
        return studentService.studentByDepartment(dept);
    }
}
