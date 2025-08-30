package org.codingshuttle.mridul.week1introduction.introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class appConfig {
    @Bean
    @Scope("prototype")
    apple getApple(){
        return new apple();
    }
}
