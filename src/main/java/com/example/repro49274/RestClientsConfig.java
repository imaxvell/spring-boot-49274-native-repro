package com.example.repro49274;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(group = "myclient", types = MyClient.class)
public class RestClientsConfig {
}
