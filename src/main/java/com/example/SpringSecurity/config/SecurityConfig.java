package com.example.SpringSecurity.config;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


//If we want to perform post, put or delete requests with spring security
//we need to send csrf token in the header each time from postman
//we can disable this by using custom filter - http.build();
//We dont hv to go through default filter chain provided by spring security
//SecurityFilterChain: The central concept. It's a chain of Filter objects, each responsible for a specific aspect of security (authentication, authorization, etc.). The order of these filters is crucial.
//Component-based Configuration: A more modern approach using @Configuration and @Bean to define security configuration components.


@Configuration
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(customizer -> customizer.disable()) // removes csrf - instead we are creating new sessionId during each request - also can do post, put and delete without any issues
                .authorizeHttpRequests(request -> request
                        .requestMatchers("register", "login") //wont authenticate for these urls
                        .permitAll()
                        .anyRequest().authenticated()) //enables authentication for all - remove top 2 lines if u want all requests to have authentication
                //.formLogin(Customizer.withDefaults()) //for browser - creates login page
                .httpBasic(Customizer.withDefaults()) //for postman
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //creates new session ID when we reload for safety and removes the need for csrf
                .build();
    }

    //for customized username and password
    //we are bypassing regular security filters and creating our own UserDetailsService
    //just to try - hard coded - not a good thing
    //UserDetailsService is responsible to verify user details
//    @Bean
//    public UserDetailsService userDetailsService(){ //since UserDetailsService is a service we can use inbuild class that implements UserDetailsService - InMemoryUserDetailsManager
//
//        UserDetails user1 = User
//                .withDefaultPasswordEncoder()
//                .username("Srish")
//                .password("s123")
//                .roles("USER")
//                .build();
//
//        UserDetails user2 = User
//                .withDefaultPasswordEncoder()
//                .username("S")
//                .password("s@123")
//                .roles("USER")
//                .build();
//
//        return new InMemoryUserDetailsManager(user1, user2);
//    }


    //Each time we get username and password from the form, it is an authentication obj which is still not authenticated.
    // it goes to Authentication Provider which provides the service of checking it
    //then it creates an authenticated object. This happens by default in spring security
    //but we want to create our own Authenticator provider so we can connect to db n all
    // we can change authenticator provider all togethers and can be done as below:

    @Bean
    public AuthenticationProvider authenticationProvider(){ //AuthenticationProvider interface -DaoAuthenticationProvider class that implements that interface
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12)); //- for encoding
        //provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); - for no encoding
        provider.setUserDetailsService(userDetailService); //creating our own userDetailService - UserDetailsService is responsible to verify user details
        return provider;
    }
}
