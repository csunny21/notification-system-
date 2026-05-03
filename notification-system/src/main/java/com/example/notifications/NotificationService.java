package com.example.notifications;

public interface NotificationService {
    void send(String message);
}

//Interface is an abstraction
//Email, SMS can plug in
//Dependency Inversion Principle