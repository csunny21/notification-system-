package com.example.notifications.exceptions;

public class InvalidChannelException extends RuntimeException {

    public InvalidChannelException(String channel) {
        super("Invalid notification channel: " + channel +
                ". Supported values are Email or SMS.");
    }
}
