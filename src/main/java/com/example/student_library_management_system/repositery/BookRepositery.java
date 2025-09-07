package com.example.student_library_management_system.repositery;

import com.example.student_library_management_system.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepositery extends JpaRepository<Book,Integer> {
}
