package com.hoanganh.baitap8;

import com.hoanganh.baitap8.configs.StorageProperties;
import com.hoanganh.baitap8.services.IStorageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.CharacterEncodingFilter;

@SpringBootApplication
@Configuration
@EnableConfigurationProperties(StorageProperties.class)
public class Baitap8Application {
	@Bean
	@Order(Ordered.HIGHEST_PRECEDENCE)
	CharacterEncodingFilter characterEncodingFilter() {
		CharacterEncodingFilter filter = new CharacterEncodingFilter();
		filter.setEncoding("UTF-8");
		filter.setForceEncoding(true);
		return filter;
	}
	public static void main(String[] args) {
		SpringApplication.run(Baitap8Application.class, args);
	}

	@Bean
	CommandLineRunner init(IStorageService storageService) {
		return args -> storageService.init();
	}
}
