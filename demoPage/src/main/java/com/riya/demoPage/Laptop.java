package com.riya.demoPage;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class Laptop implements Computer {
    public void build(){
        System.out.println("Compile my attitude");

    }
}
