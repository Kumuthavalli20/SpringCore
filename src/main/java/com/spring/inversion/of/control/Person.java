package com.spring.inversion.of.control;

import org.springframework.stereotype.Component;

@Component
public class Person {
    public void walk() {
        System.out.println("Person is walking");
    }
}
