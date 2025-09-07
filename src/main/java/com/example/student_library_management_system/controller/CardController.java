package com.example.student_library_management_system.controller;

import com.example.student_library_management_system.model.Card;
import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.services.CardServices;
import com.example.student_library_management_system.services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/card/apis")
public class CardController {
    @Autowired
    CardServices cardServices;
    @PostMapping("/save")
    public String saveCard(@RequestBody Card card){
        String response = cardServices.saveCard(card);
        return response;
    }
    @GetMapping("/findall") // this is url for geting data
    public List<Card> findAllCard(){ // get or find all card api and logic in cardServicse
        List<Card> response = cardServices.getAllCard();
        return response;
    }
}
