package com.wissensalt.test.sar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppAuditorAwareTest {

    @Mock
    private SecurityContextHolder securityContextHolder;

    @InjectMocks
    private AppAuditorAware appAuditorAware;

    @BeforeEach
    public void setup() {
        SecurityContextHolder.setContext(securityContextHolder);
    }

    @Test
    public void testGetCurrentAuditor_WithAuthenticatedUser() {
        // Arrange
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("TEST_USER");
        SecurityContextImpl securityContext = new SecurityContextImpl(authentication);
        when(securityContextHolder.getContext()).thenReturn(securityContext);

        // Act
        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("TEST_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithoutAuthenticatedUser() {
        // Arrange
        when(securityContextHolder.getContext()).thenReturn(null);

        // Act
        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithException() {
        // Arrange
        when(securityContextHolder.getContext()).thenThrow(new RuntimeException());

        // Act
        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithNullAuthentication() {
        // Arrange
        SecurityContextImpl securityContext = new SecurityContextImpl(null);
        when(securityContextHolder.getContext()).thenReturn(securityContext);

        // Act
        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithNullAuthenticationName() {
        // Arrange
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(null);
        SecurityContextImpl securityContext = new SecurityContextImpl(authentication);
        when(securityContextHolder.getContext()).thenReturn(securityContext);

        // Act
        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", auditor.get());
    }
}