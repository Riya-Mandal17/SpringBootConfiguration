package com.riya.demoPage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoPageApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(DemoPageApplication.class, args); //it create a container for me
		Dev obj = context.getBean(Dev.class);
		obj.build();
	}

}
