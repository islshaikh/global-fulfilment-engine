package service;

import events.OrderProcessedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListenerService {

    private static final Logger log = LoggerFactory.getLogger(NotificationListenerService.class);

    @EventListener
    public void handleShippingLogistics(OrderProcessedEvent event){

        var order = event.getOrder();
        log.info("Order processed for Order ID: {}. Initiating shipping logistics.", order.getOrderId());
        // Additional logic for shipping logistics can be added here
    }
}
