package service;

import events.OrderProcessedEvent;
import model.Order;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderFulfillmentService {

    private final  ApplicationEventPublisher eventPublisher;
    private final FulfilmentQueueManager queueManager;

    public OrderFulfillmentService(ApplicationEventPublisher eventPublisher, FulfilmentQueueManager queueManager) {
        this.eventPublisher = eventPublisher;
        this.queueManager = queueManager;
    }

    public void executeNextOrder(Order order) {
        //validation checks and innventory deductions
        queueManager.enqueOrder(order);

        //BROADCAST: Pass 'this' as the source context along with the order payload
        OrderProcessedEvent event = new OrderProcessedEvent(this, order);

        eventPublisher.publishEvent(event);
        queueManager.removeOrder(order);

    }


}
