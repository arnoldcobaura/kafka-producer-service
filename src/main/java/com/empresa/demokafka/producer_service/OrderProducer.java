package com.empresa.demokafka.producer_service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

  private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

  public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void send(OrderEvent event) {
    kafkaTemplate.send("orders", event); // Por defecto se crea el topic si no existe con el nombre "orders"
    System.out.println("Evento enviado: " + event);
  }
}