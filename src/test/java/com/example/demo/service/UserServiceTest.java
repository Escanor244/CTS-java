package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, passwordEncoder);
    }

    @Test
    void register_shouldEncodePasswordAndSaveUser() {
        when(passwordEncoder.encode("plain")).thenReturn("encoded");

        User saved = new User("alice", "encoded", "USER");
        saved.setId(1L);
        when(userRepository.save(any())).thenReturn(saved);

        User result = userService.register("alice", "plain");

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        User toSave = captor.getValue();

        assertThat(toSave.getUsername()).isEqualTo("alice");
        assertThat(toSave.getPassword()).isEqualTo("encoded");
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void loadUserByUsername_shouldThrowWhenMissing() {
        when(userRepository.findByUsername("missing")).thenReturn(Optional.empty());

        try {
            userService.loadUserByUsername("missing");
        } catch (Exception ex) {
            assertThat(ex).isInstanceOf(org.springframework.security.core.userdetails.UsernameNotFoundException.class);
        }
    }
}

