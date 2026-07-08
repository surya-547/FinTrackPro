package com.micro.Person.security;

import com.micro.Person.model.Authority;
import com.micro.Person.model.Person;
import com.micro.Person.dao.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.List;

public class SecurityUserDetails implements UserDetailsService {

    private final UserRepository userRepository;

    public SecurityUserDetails(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Bean
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Person user= userRepository.findByEmail(email);

        List<GrantedAuthority> authorities = new ArrayList<>();

        List<Authority> authoritiesFromDB = user.getAuthorities();
        for(Authority authority: authoritiesFromDB){
            authorities.add(new SimpleGrantedAuthority(authority.getRole()));
        }
        UserDetails userDetails = User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .build();
        return userDetails;
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
