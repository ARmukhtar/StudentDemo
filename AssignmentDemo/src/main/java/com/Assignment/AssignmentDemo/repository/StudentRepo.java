package com.Assignment.AssignmentDemo.repository;

import com.Assignment.AssignmentDemo.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface StudentRepo extends JpaRepository<StudentModel,Integer> {
    List<StudentModel> findByDepartment(String obj);
}
