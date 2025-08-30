package org.codingshuttle.mridul.week1introduction.introduction.HomeWork;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="cake.type", havingValue = "strawberry")
public class StrawberrySyrupImpl implements Syrup {
    public void getSyrupType() {
        System.out.println("Strawberry syrup is used");
    }
}
