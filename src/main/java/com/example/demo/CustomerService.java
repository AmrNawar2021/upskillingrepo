package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CustomerService {

    @Autowired
    CustomerRepo customerRepo;


    public List<CustomerModel> getAllCustomers(){
        return customerRepo.findAll();
    }


}
