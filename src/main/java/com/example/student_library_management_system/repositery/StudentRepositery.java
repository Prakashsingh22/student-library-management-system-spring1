package com.example.student_library_management_system.repositery;

import com.example.student_library_management_system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepositery extends JpaRepository<Student,Integer> {

    // write our own customized quires

    @Query(nativeQuery = true, value = "select * from student where email = :inputEmail")
    public Student getStudentByEmail(String inputEmail);

    @Query(nativeQuery = true,value = "select * from student where dept = :inputDept")
    public List<Student> getStudentByDept(String inputDept);



}
