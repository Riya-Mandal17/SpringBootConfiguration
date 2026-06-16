package com.riya.demoPage;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer{
    public void build(){
        System.out.println("I'm recompile it bt different way");
    }
}
