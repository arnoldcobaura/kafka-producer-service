package com.empresa.demokafka.producer_service;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

  private final OrderProducer producer;

  public OrderController(OrderProducer producer) {
    this.producer = producer;
  }

  @PostMapping
  public String createOrder() {
    producer.send(new OrderEvent(1L, 99.90));
    return "Order event sent";
  }
}