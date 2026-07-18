package factory;


import model.Order;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class OrderFactory {

    public Order createStandardOrder(String customerId, String targetSku, int quantity)
    {
        String generatedOrderId = "ORD-" + UUID.randomUUID().toString().toUpperCase();
        return new Order(
                generatedOrderId,
                customerId,
                targetSku,
                quantity
        );
    }


}
