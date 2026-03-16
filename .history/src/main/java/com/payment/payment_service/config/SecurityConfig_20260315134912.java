package com.payment.payment_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;

// import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions(frame -> frame.disable())) // allow H2 console
            .authorizeHttpRequests(auth -> auth
             .requestMatchers("/h2-console/**").permitAll()
                .requestMatchers("/api/payment/**").permitAll()
                .anyRequest().permitAll()
                // .requestMatchers("/admin/**").hasRole("GLOBAL_ADMIN")
                // .requestMatchers("/admin/**").hasRole("GLOBAL_ADMIN")
            );

        return http.build();
    }
    //   @Bean
    // public UserDetailsService users() {

    //     UserDetails admin = User.builder()
    //             .username("admin")
    //             .password("{noop}admin123")
    //             .roles("GLOBAL_ADMIN")
    //             .build();

    //     return new InMemoryUserDetailsManager(admin);
    // }
}