package com.example.student_library_management_system.services;

import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.repositery.StudentRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServices {
    @Autowired
    StudentRepositery studentRepositery;
    public String saveStudent(Student student){
        studentRepositery.save(student);
        return "Student Save Successfully";
    }
    public List<Student> getAllStudent(){   // find or get all student logic with api in studentcontroller
        List<Student> studentsList = studentRepositery.findAll();
        if(studentsList.isEmpty()){
            throw new RuntimeException("Student list is Empty");
        }
        return studentsList;
    }
    public Student getStudentById(int id){
        Optional<Student> studentOptional = studentRepositery.findById(id);
        if(studentOptional.isPresent()){
            return studentOptional.get();
        }else{
            return null;
        }
    }
    public String studentUpdateUsingPut(int id, Student newStudentRequest){
        // find student by id
        // if student is existing
        // then update student
        Student existingStudent = getStudentById(id);
        if(existingStudent!=null){
            studentRepositery.save(newStudentRequest);
            return "Student Updated Successfully";
        }else {
            return "Student Not found hence can not updated";
        }
    }

    public String studentUpdateUsingPatch(int id, String newEmail){
        // find student by id
        // if student is existing
        // then update student
        Student existingStudent = getStudentById(id);
        if(existingStudent!=null){
            existingStudent.setEmail(newEmail);
            studentRepositery.save(existingStudent);
            return "Student Updated Successfully";
        }else {
            return "Student Not found hence can not updated";
        }
    }

    public String deleteStudentById(int id){
        studentRepositery.deleteById(id);
        return "Student with " + id + "got deleted successfully";
    }

    // logic of pagination and pagination with sorting api in student controller

    public List<Student> getStudentByPagination(int pageNo, int pageSize){
        List<Student> studentList = studentRepositery.findAll(PageRequest.of(pageNo,pageSize,Sort.by("name"))).getContent();
        return studentList;

    }
    // customize quires some
    public Student getStudentByEmail(String email){
        Student student= studentRepositery.getStudentByEmail(email);
        return student;
    }
    public List<Student> getStudentByDept(String dept){
        List<Student> studentList= studentRepositery.getStudentByDept(dept);
        return studentList;
    }
    // ----------- customize quires ------------------
}
