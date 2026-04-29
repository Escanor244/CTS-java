package com.example.demo.service;

import com.example.demo.model.OrderEntity;
import com.example.demo.model.User;
import com.example.demo.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private RazorpayService razorpayService;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(orderRepository, razorpayService);
    }

    @Test
    void createOrder_shouldCallRazorpay_andSaveOrder() {
        User user = new User("bob", "pwd", "USER");
        when(razorpayService.createOrder(100.0)).thenReturn("rp_123");

        OrderEntity persisted = new OrderEntity(user, 100.0, "CREATED", "rp_123");
        persisted.setId(42L);
        when(orderRepository.save(any())).thenReturn(persisted);

        OrderEntity r = orderService.createOrder(user, 100.0);

        ArgumentCaptor<OrderEntity> captor = ArgumentCaptor.forClass(OrderEntity.class);
        verify(orderRepository).save(captor.capture());
        OrderEntity saved = captor.getValue();

        assertThat(saved.getAmount()).isEqualTo(100.0);
        assertThat(saved.getRazorpayOrderId()).isEqualTo("rp_123");
        assertThat(r.getId()).isEqualTo(42L);
    }
}

