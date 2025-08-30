package org.codingshuttle.mridul.week1introduction.introduction.HomeWork;

import org.springframework.stereotype.Service;

@Service
public class CakeBaker {
    final private Frosting frosting;
    final private Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake() {
        syrup.getSyrupType();
        frosting.getFrostingType();
        System.out.println("Cake is baked.");
    }
}
