package org.codingshuttle.mridul.week1introduction.introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class apple {
    void eatApple(){
        System.out.println("i eat apple.");
    }

    @PreDestroy
    void callThisBeforeServerStop1(){
        System.out.println("Bean is destroyed1");
    }

    @PostConstruct
    void callThisBeforeBeanUsed() {
        System.out.println("Bean is initalised");
    }

    @PostConstruct
    void callThisBeforeBeanUsed1() {
        System.out.println("Bean is initalised1");
    }

    @PreDestroy
    void callThisBeforeServerStop(){
        System.out.println("Bean is destroyed");
    }


}
