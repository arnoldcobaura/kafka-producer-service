package com.empresa.demokafka.producer_service;

public class OrderEvent {

    private Long orderId;
    private Double total;

    // Constructor vacío (importante para Jackson)
    public OrderEvent() {
    }

    public OrderEvent(Long orderId, Double total) {
        this.orderId = orderId;
        this.total = total;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "OrderEvent{" +
                "orderId=" + orderId +
                ", total=" + total +
                '}';
    }
}
