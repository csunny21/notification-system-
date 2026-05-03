package com.example.notifications;

import org.springframework.stereotype.Component;

@Component("sms")// email is no longer the primary
//naming becomes key, config refer directly
public class SmsNotificationService implements NotificationService{

    @Override
    public void send(String message) {
        System.out.println("Sending SMS Notification: " + message);
    }
}
