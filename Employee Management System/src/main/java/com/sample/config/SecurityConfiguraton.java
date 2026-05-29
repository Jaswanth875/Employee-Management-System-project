package com.sample.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguraton {
	
	@Bean
	UserDetailsService userDetailService() {
		UserDetails u1 = org.springframework.security.core.userdetails
				            .User.withUsername("User1").password(passwordEncoder().encode("Pass1")).roles("USER").build();
		
		UserDetails u2 = org.springframework.security.core.userdetails
	            .User.withUsername("User2").password(passwordEncoder().encode("Pass2")).roles("MANAGER").build();
		
		UserDetails u3 = org.springframework.security.core.userdetails
	            .User.withUsername("Admin").password(passwordEncoder().encode("admin1")).roles("ADMIN").build();
		
		return new InMemoryUserDetailsManager(u1,u2,u3);
		
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
     
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
		
		httpSecurity.csrf(csrfCustomizer->csrfCustomizer.disable());
		httpSecurity.authorizeHttpRequests(request->
		                      request.requestMatchers("/welcome")
		                      .permitAll().anyRequest().authenticated());
		
		httpSecurity.httpBasic(Customizer.withDefaults());
		httpSecurity.sessionManagement(session->
		                               session.sessionCreationPolicy
		                               (SessionCreationPolicy.STATELESS));
		
		return httpSecurity.build(); 
	
		
	}
}
