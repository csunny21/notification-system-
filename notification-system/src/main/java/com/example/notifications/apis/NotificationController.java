package com.example.notifications.apis;

import com.example.notifications.NotificationManager;
import com.example.notifications.persistence.NotificationLog;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//@Tag(name = "Notifications", description = "Notification management APIs")
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationManager notificationManager;

    public NotificationController(NotificationManager notificationManager) {
        this.notificationManager = notificationManager;
    }
      /* Previous lab code
    @Operation(summary = "Send a notification",
               description = "Send a notification using Email or SMS Channel")

    //Swagger annotation document the endpoints and responses
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notification sent successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })

    @PostMapping("/send")
    public String send(@RequestBody String body) {
        return "Ok received: " + body;
    }
     */

    @PostMapping("/send")
    public ResponseEntity<?> sendNotification(@RequestBody NotificationRequest request) {

        notificationManager.sendNotification(request.getMessage(), request.getChannel());

        return ResponseEntity.ok(
                Map.of(
                        "status", "Success",
                        "message", "Notification sent successfully"));
    }

    @GetMapping
    public ResponseEntity<?> getAllNotifications() {
        return ResponseEntity.ok(
                notificationManager.getAllNotifications()
        );
    }

    @GetMapping("/test-db")
    public ResponseEntity<?> testDatabaseConnection() {
        return ResponseEntity.ok(
                Map.of(
                        "status", "Ok",
                        "message","Database connection working"));
    }
/* Previous Lab Code
    @GetMapping
    public ResponseEntity<?> getAllNotifications() {
        List<NotificationLog> notifications = notificationManager.getAllNotifications();
      //  return ResponseEntity.ok(notificationManager.getAllNotifications());
        if (notifications.isEmpty()) {
            return ResponseEntity.ok(
                    Map.of("status", "Success",
                            "message", "No notifications found",
                            "data", List.of()));
        }
    return ResponseEntity.ok(
            Map.of(
                    "status", "Success",
                    "data", notifications));
            }
 */
}
