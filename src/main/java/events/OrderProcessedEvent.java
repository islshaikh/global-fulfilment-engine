package events;

import model.Order;
import org.springframework.context.ApplicationEvent;

public class OrderProcessedEvent extends ApplicationEvent {

    private final Order order;

    public OrderProcessedEvent(Object source, Order order) {
        super(source);
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }

}
