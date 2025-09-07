package com.example.student_library_management_system.controller;

import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/apis")
public class StudentController {
    @Autowired
    StudentServices studentServices;
    @PostMapping("/save")
    public String saveStudent(@RequestBody Student student){
        String response = studentServices.saveStudent(student);
        return response;
    }
    @GetMapping("/findall") // this is url for geting data
    public List<Student> findAllStudent() { // get or find all student api and logic in studentServicse
        try {
            List<Student> response = studentServices.getAllStudent();
            return response;
        } catch (Exception e) {
            System.out.println("Exception occur : " + e.getMessage());
            return null;
        }
    }
    @GetMapping("/findById/{id}")
    public Student findStudentById(@PathVariable int id){
        Student student = studentServices.getStudentById(id);
        return student;
    }
    @PutMapping("/updatePut/{id}")
    public String studentUpadteUsingPut(@PathVariable int id, @RequestBody Student student){
        String response = studentServices.studentUpdateUsingPut(id,student);
        return response;
    }
    @PatchMapping("/updatePatch/{id}")
    public String studentUpadteUsingPatch(@PathVariable int id, @RequestParam String newEmail){
        String response = studentServices.studentUpdateUsingPatch(id,newEmail);
        return response;
    }
    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable int id){
        String response = studentServices.deleteStudentById(id);
        return response;
    }

    // pagination and pagination with sorting with name  and student service in which logic

    @GetMapping("/findByPage")
    public List<Student> getStudentByPagination(@RequestParam int  pageNo, @RequestParam int pageSize){
        List<Student> studentList = studentServices.getStudentByPagination(pageNo,pageSize);
        return studentList;
    }
    @GetMapping("/findByEmail")
    public Student getStudentByEmail(@RequestParam String  email){
        Student student = studentServices.getStudentByEmail(email);
        return student;
    }
    @GetMapping("/findByDept")
    public List<Student>getStudentByDept(@RequestParam String dept){
        List<Student> studentList = studentServices.getStudentByDept(dept);
        return studentList;
    }


}
