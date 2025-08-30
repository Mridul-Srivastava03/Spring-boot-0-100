package org.codingshuttle.mridul.week1introduction.introduction.HomeWork;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="cake.type", havingValue = "chocolate")
public class ChocolateFrostingImpl implements Frosting {
    public void getFrostingType() {
        System.out.println("Chocolate Frosting is used");
    }
}
