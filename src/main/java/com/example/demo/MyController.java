package com.example.demo;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {


    @Autowired
    CustomerService customerService;


    @GetMapping("/all")
    public List<CustomerModel> getAllCustomers(){
        return customerService.getAllCustomers();
    }







    @GetMapping("/name")
    public String getName(){
        return "Mohamed";
    }

    @GetMapping("/desc")
    public String getDescription(){
        return "pla pla pla";
    }




}
