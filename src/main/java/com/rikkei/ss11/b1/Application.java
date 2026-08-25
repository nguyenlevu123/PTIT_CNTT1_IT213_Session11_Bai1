package com.rikkei.ss11.b1;

import com.rikkei.ss11.b1.service.OtelBatchExporterConfigService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final OtelBatchExporterConfigService configService;

    public Application(OtelBatchExporterConfigService configService) {
        this.configService = configService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        configService.verifyOtlpConnectionAndDefenseParams();
    }
}
