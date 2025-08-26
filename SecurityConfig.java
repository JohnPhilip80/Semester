package edu.cca.john.semester.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        return httpSecurity
        		.csrf(csrf -> csrf.disable())
        		.authorizeHttpRequests(request-> request
                		.anyRequest().permitAll())
        		.build();
	}
}
