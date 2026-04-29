package com.example.demo.dto;

public class OrderResponse {
    private Long orderId;
    private String razorpayOrderId;
    private String status;

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getRazorpayOrderId() { return razorpayOrderId; }
    public void setRazorpayOrderId(String razorpayOrderId) { this.razorpayOrderId = razorpayOrderId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

