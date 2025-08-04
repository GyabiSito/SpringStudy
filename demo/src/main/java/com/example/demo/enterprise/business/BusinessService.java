package com.example.demo.enterprise.business;

import com.example.demo.enterprise.services.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BusinessService{
    @Autowired
    private DataService dataService;
    public long calculateSome(){
        List<Integer> datos=dataService.getData();
        return datos.stream().reduce(Integer::sum).get();
    }
}
