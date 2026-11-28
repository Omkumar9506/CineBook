package com.example.ticketbooking;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicketBookingApplication {

    public static void main(String[] args) {
        // Avoid legacy JVM timezone IDs (e.g. Asia/Calcutta) rejected by PostgreSQL 16.
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        SpringApplication.run(TicketBookingApplication.class, args);
    }
}
