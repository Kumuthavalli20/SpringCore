package com.spring.inversion.of.control;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac=new AnnotationConfigApplicationContext(MyConfiguration.class);
		Person p=ac.getBean(Person.class);
		p.walk();
	}
}