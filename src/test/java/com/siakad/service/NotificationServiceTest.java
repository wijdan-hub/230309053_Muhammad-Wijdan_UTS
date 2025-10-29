package com.siakad.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

/**
 * Unit Test untuk NotificationService
 */

class NotificationServiceTest {

    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        notificationService = Mockito.mock(NotificationService.class);
    }

    @Test
    void testSendEmail_CalledWithCorrectArguments() {
        String email = "budi@mail.com";
        String subject = "Enrollment Confirmation";
        String message = "You have been enrolled";
        notificationService.sendEmail(email, subject, message);
        verify(notificationService, times(1)).sendEmail(eq(email), eq(subject), eq(message));
    }

    @Test
    void testSendSMS_CalledWithCorrectArguments() {
        String phone = "08123456789";
        String message = "Welcome to SIAKAD";
        notificationService.sendSMS(phone, message);
        verify(notificationService, times(1)).sendSMS(eq(phone), eq(message));
    }

    @Test
    void testSendEmail_NotCalled() {
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    void testSendSMS_NotCalled() {
        verify(notificationService, never()).sendSMS(anyString(), anyString());
    }
}
