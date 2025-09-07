package com.example.student_library_management_system.repositery;

import com.example.student_library_management_system.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepositery extends JpaRepository<Card,Integer> {
}
