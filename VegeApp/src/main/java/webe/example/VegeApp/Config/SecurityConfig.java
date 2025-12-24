package webe.example.VegeApp.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

        httpSecurity.csrf((csrf)-> csrf.disable())
                .authorizeHttpRequests((auth)-> auth
                        .requestMatchers("/auth/register", "/auth/login").permitAll()
                        .requestMatchers("/product/all").permitAll()
                        .requestMatchers("/product/del").hasRole("ADMIN")
                        .requestMatchers("/product/select").hasRole("USER")
                        .requestMatchers("/product/profile").hasAnyRole("USER","ADMIN")
                        .anyRequest().authenticated()
                ).httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration){
        return configuration.getAuthenticationManager();
    }

//   @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails user= User.builder()
//                .username("prem")
//                .password(passwordEncoder().encode("prem123"))
//                .roles("USER")
//                .build();
//
//        UserDetails admin=User.builder()
//                .username("ajay")
//                .password(passwordEncoder().encode("ajay123"))
//                .roles("ADMIN")
//                .build();
//        return new InMemoryUserDetailsManager(user,admin);
//    }


}
