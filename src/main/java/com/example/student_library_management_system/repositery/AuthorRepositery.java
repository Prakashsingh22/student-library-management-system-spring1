package com.example.student_library_management_system.repositery;

import com.example.student_library_management_system.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepositery extends JpaRepository<Author,Integer> {
}
