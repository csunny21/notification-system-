package com.example.notifications;
//import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary Spring will choose this because of multiple implementations same interface
//choice, use email first @Primary

@Component("email") // creates bean, spring manages the object
// naming creates a key, config can refer directly
public class EmailNotificationService implements NotificationService{

  @Override
    public void send(String message) {
      System.out.println("Sending Email notification: " + message);
  }
}

