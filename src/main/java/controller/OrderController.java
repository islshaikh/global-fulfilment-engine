package controller;

import factory.OrderFactory;
import model.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.FulfilmentQueueManager;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final FulfilmentQueueManager queueManager;
    private final OrderFactory orderFactory;

    public OrderController(FulfilmentQueueManager queueManager, OrderFactory orderFactory) {
        this.queueManager = queueManager;
        this.orderFactory = orderFactory;
    }

    @PostMapping("/ingest")
    public ResponseEntity<String> receiveOrder( @RequestParam String customerId, @RequestParam String targetSku, @RequestParam int quantityOrders) {
        Order order = orderFactory.createStandardOrder(customerId, targetSku, quantityOrders);
        queueManager.enqueOrder(order);
        return ResponseEntity.ok("Order received successfully");
    }


    @PostMapping("/submit")
    ResponseEntity<String> submitOrder(@RequestBody Order order){
        queueManager.enqueOrder(order);
        return ResponseEntity.ok("Order submitted successfully");
    }

}
