package com.example.demo.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Disable CSRF for development (necessary for POST/PUT from React)
            .csrf(csrf -> csrf.disable())
            // 2. Enable CORS with the settings from your WebConfig
            .cors(cors -> cors.configure(http))
            // 3. Permit all requests to your API endpoints
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/add", "/getCourses", "/update/**", "/delete/**", "/").permitAll()
                .anyRequest().authenticated()
            )
            // 4. Disable the default login form redirect (fixes the 302 error)
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable());

        return http.build();
    }
}