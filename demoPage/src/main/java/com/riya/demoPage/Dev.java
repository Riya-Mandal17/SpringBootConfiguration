package com.riya.demoPage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    @Autowired //fied Injection
    @Qualifier("laptop")
    private Computer computer;
    public void build(){
        computer.build();
        System.out.println("Working on myself");
    }
}
