package com.servicetradingappication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ServiceTradingAppicationApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceTradingAppicationApplication.class, args);
    }

}
