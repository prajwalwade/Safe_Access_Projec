package com.SafeAccess.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

@Configuration
public class SecurityConfig {
    private JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       //h(cd)2
        http.csrf().disable().cors().disable();
        //haap
        //http.authorizeHttpRequests().anyRequest().permitAll();
        http.authorizeHttpRequests()
                        .requestMatchers("/api/v1/auth/signUp","/api/v1/auth/signIn")
                        .permitAll();

        //this code of line help us to run AuthorizationFilter.class before jwtFilter class
        http.addFilterBefore(jwtFilter, AuthorizationFilter.class);

        return http.build();

    }
}
