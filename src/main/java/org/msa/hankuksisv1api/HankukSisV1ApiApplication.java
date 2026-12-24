package org.msa.hankuksisv1api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan // JwtProperties, CookieProperties 등 설정값 클래스를 등록
public class HankukSisV1ApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(HankukSisV1ApiApplication.class, args);
    }
}