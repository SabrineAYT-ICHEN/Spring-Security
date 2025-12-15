package com.estn.gc_tp1;

import com.estn.gc_tp1.entities.Client;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
import com.estn.gc_tp1.repositories.ClientRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

@SpringBootApplication//(exclude = {SecurityAutoConfiguration.class})
public class GcTp1Application {

    public static void main(String[] args) {
        SpringApplication.run(GcTp1Application.class, args);
    }
    @Bean
    CommandLineRunner start(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(Client.builder()
                    .nom("alami")
                    .age(30)
                    .build());
            clientRepository.save(Client.builder()
                    .nom("Adnani")
                    .age(30)
                    .build());

            clientRepository.findAll().forEach(client -> System.out.println(client));

        };
    }
    @Bean
    CommandLineRunner jdbcAuthentication(JdbcUserDetailsManager jdbcUserDetailsManager, PasswordEncoder passwordEncoder) {
        return args -> {
            jdbcUserDetailsManager.createUser(
                    User
                            .withUsername("user1")
                            .password(passwordEncoder.encode("1234"))
                            .roles("USER")
                            .build());

        jdbcUserDetailsManager.createUser(
                User
                        .withUsername("user2")
                        .password(passwordEncoder.encode("1234"))
                        .roles("USER")
                        .build());

            jdbcUserDetailsManager.createUser(
                    User
                            .withUsername("admin1")
                            .password(passwordEncoder.encode("1234"))
                            .roles("USER","ADMIN")
                            .build());
    };
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

