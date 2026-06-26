package com.hieulc.minispring;

import com.hieulc.minispring.annotation.Repository;

@Repository
public class MyRepo {
    public String getRepo(){
        return "Hello from Repo";
    }
}
