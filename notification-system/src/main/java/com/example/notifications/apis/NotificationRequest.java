package com.example.notifications.apis;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class NotificationRequest {

    //controls field description, show allowed values
    @Schema(description = "Message to be sent",
            example = "Welcome to Spring Boot")

    @NotBlank
    private String message;

    @Schema(description = "Notification channel",
            example = "Email",
            allowableValues = {"Email", "SMS"})

    @NotBlank
    @Pattern(regexp = "Email|SMS")
    private String channel;

    //old lab properties
   // private String message;
   // private String channel;

    //getter and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
