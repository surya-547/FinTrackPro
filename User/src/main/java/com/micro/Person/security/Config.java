package com.micro.Person.security;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Config {


    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

       httpSecurity.csrf(csrf -> csrf.disable()
                .authorizeHttpRequests(auth -> auth.requestMatchers("/signup")
                        .permitAll()
                        .anyRequest().permitAll()))
               .formLogin(Customizer.withDefaults())
               .httpBasic(Customizer.withDefaults());
           return httpSecurity.build();


    }
}
