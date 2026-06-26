package com.hieulc.minispring;

import com.hieulc.minispring.annotation.Autowired;
import com.hieulc.minispring.annotation.Component;

@Component
public class MyService {

    @Autowired
    MyRepo myRepo;

    public void printService(){
        System.out.println("This is my service");
        System.out.println(myRepo.getRepo());
    }

}
