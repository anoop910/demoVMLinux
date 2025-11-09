package com.anoop.Config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@EnableConfigurationProperties
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    Map<String, String> message = new HashMap<>();

    Map<String, String> name = new HashMap<>();
    
}
