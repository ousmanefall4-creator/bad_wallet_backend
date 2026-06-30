package com.example.bad_wallet_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class BadWalletBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BadWalletBackendApplication.class, args);
    }

}