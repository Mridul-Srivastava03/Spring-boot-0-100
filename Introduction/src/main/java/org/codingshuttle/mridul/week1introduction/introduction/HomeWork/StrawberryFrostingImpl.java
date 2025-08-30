package org.codingshuttle.mridul.week1introduction.introduction.HomeWork;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="cake.type", havingValue = "strawberry")
public class StrawberryFrostingImpl implements  Frosting {
    public void getFrostingType() {
        System.out.println("Strawberry Frosting is used");
    }
}
git