package com.Assignment.AssignmentDemo.service;

import com.Assignment.AssignmentDemo.model.StudentModel;
import com.Assignment.AssignmentDemo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public  StudentModel newStudent(StudentModel studentobject) {
        return studentRepo.save(studentobject);
    }

    public List<StudentModel> newStudents(List<StudentModel> studentobjects) {
        return studentRepo.saveAll(studentobjects);
    }

    public List<StudentModel> allStudent() {
        return studentRepo.findAll();
    }

    public StudentModel getStudent(int id) {
        return studentRepo.findById(id).get();
    }

    public String removeStudent(int id){
        studentRepo.deleteById(id);

        return  "The book object has been deleted successfully";
    }

    public StudentModel editStudent(int id, StudentModel studentObj){
        StudentModel studentToEdit = studentRepo.findById(id).get();

        studentToEdit.setFirstName(studentObj.getFirstName());
        studentToEdit.setLastName(studentObj.getLastName());
        studentToEdit.setAge(studentObj.getAge());
        studentToEdit.setEmailAddress(studentObj.getEmailAddress());
        studentToEdit.setGender(studentObj.getGender());
        studentToEdit.setHomeTown(studentObj.getHomeTown());
        studentToEdit.setHomeCountry(studentObj.getHomeCountry());
        studentToEdit.setDepartment(studentObj.getDepartment());

        return studentRepo.save(studentObj);

    }

    public List<StudentModel> studentByDepartment(String dept){
        return studentRepo.findByDepartment(dept);
    }
}
