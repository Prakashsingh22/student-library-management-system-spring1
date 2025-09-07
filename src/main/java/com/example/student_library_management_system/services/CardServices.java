package com.example.student_library_management_system.services;

import com.example.student_library_management_system.model.Card;
import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.repositery.CardRepositery;
import com.example.student_library_management_system.repositery.StudentRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardServices {
    @Autowired
    CardRepositery cardRepositery;
    public String saveCard(Card card){
        cardRepositery.save(card);
        return "Card Save Successfully";
    }
    public List<Card> getAllCard(){   // find or get all card logic with api in cardcontroller
        List<Card> CardList = cardRepositery.findAll();
        return CardList;

    }
}
