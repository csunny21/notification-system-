package com.example.notifications;
//dependency is required
//Spring sees constructor
//Finds NotificationService bean
//injects class - EmailNotificationService

//With the Setter Spring creates the object and decides what implementation
// to inject based on config
import com.example.notifications.persistence.NotificationLog;
import com.example.notifications.persistence.NotificationLogRepository;
import com.example.notifications.exceptions.InvalidChannelException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Component
public class NotificationManager {
    //Previous Lab Code
    //private final NotificationService notificationService;
    //Spring can inject all beans of the same type into a map
   //private final Map<String, NotificationService> notificationServices;
  //  private NotificationService notificationService;
   // private final NotificationProperties notificationProperties;
    private final NotificationLogRepository notificationLogRepository;

    public NotificationManager(NotificationLogRepository notificationLogRepository) {
       this.notificationLogRepository = notificationLogRepository;
   }

    public List<NotificationLog> getAllNotifications() {
        return notificationLogRepository.findAll();
    }

    public void sendNotification(String message, String channel) {

       if(!"Email".equalsIgnoreCase(channel) && !"SMS".equalsIgnoreCase(channel)) {
           throw new InvalidChannelException(channel);
       }
       NotificationLog log = new NotificationLog(message, channel,LocalDateTime.now());
       notificationLogRepository.save(log);
    }

    public void sendNotification(String s) {
    }
/* Previous Lab Code
    public void sendNotification(String message, String channel) {
        NotificationLog log = new NotificationLog(
                message, channel, LocalDateTime.now());
        notificationLogRepository.save(log);
    }

    public void sendNotification(String s) {
    }

    /*
    @Value("${notification.type}")
    private String notificationType;

    @Value("${company.name}")
    private String companyName;

    @Value("${support.email}")
    private String supportEmail;
     */

    /*
    public NotificationManager(Map<String, NotificationService> notificationServices,
                               NotificationProperties notificationProperties) {
        this.notificationServices = notificationServices;
        this.notificationProperties = notificationProperties;
    }

    //runs after spring, apply config logic
    // mimics setter style injection behavior
    @PostConstruct
    public void init() {
        // this.notificationService = notificationServices.get(notificationType);
        this.notificationService = notificationServices.get("email");
    }

    //public NotificationManager(NotificationService notificationService) {
    //this.notificationService = notificationService;
    // }

    public void sendNotification(String message, String channel) {

        if (!notificationProperties.isEnabled()) {
            System.out.println("Notifications are disabled.");
        }

        NotificationService selectedService =
                notificationServices.get(channel.toLowerCase());

        if (selectedService == null) {
            throw new IllegalArgumentException("Invalid notification center");
        }

        String fullMessage =
                message +
                        " | Sender: " + notificationProperties.getSenderName() +
                        " | Support: support@abctech,com";
        selectedService.send(fullMessage);
        //notificationService.send(fullMessage);
        /*
        String fullMessage =
                message +
                        ". Message from " + companyName +
                        ". For help contact: " + supportEmail;
        notificationService.send(fullMessage);
    }

    public void sendNotification(String message) {
        notificationService.send(message);
    }
  }
     */
}
