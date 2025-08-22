package cn.netbuffer.skywalking.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class SkywalkingDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkywalkingDemoApplication.class, args);
    }

}