package com.example.notifications;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(NotificationProperties.class) // create NotificationProperties as a bean
public class NotificationSystemApplication implements CommandLineRunner {

	private final NotificationManager notificationManager;

	public NotificationSystemApplication(NotificationManager notificationManager) {
		this.notificationManager = notificationManager;
	}

	public static void main(String[] args) {
		SpringApplication.run(NotificationSystemApplication.class, args);
	}

	@Override
	public void run (String... args) {
		notificationManager.sendNotification("Welcome to Spring!");
	}
}
