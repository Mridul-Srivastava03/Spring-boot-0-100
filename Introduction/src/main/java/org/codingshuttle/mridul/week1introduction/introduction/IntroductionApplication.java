package org.codingshuttle.mridul.week1introduction.introduction;

import org.codingshuttle.mridul.week1introduction.introduction.HomeWork.CakeBaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroductionApplication implements CommandLineRunner {
//    @Autowired
//    apple obj1;
//
//    @Autowired
//    apple obj2;
//    @Autowired
//    DBService dbService;

    @Autowired
    CakeBaker Alice;

    public static void main(String[] args) {
        SpringApplication.run(IntroductionApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

//        System.out.println(dbService.getData());
//        obj1.eatApple();
//        obj2.eatApple();
//        System.out.println(obj1.hashCode());
//        System.out.println(obj2.hashCode());

        Alice.bakeCake();
    }
}
