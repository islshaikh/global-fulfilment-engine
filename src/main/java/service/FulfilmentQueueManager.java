package service;


import exception.DuplicateOrderException;
import model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class FulfilmentQueueManager {

    private static final Logger logger = LoggerFactory.getLogger(FulfilmentQueueManager.class);

    private List<Order> processingQueue = Collections.synchronizedList(new ArrayList<>());

    private Set<String> activeCustomerRegistry = ConcurrentHashMap.newKeySet(); // to keep track of order IDs in the queue

    public void enqueOrder(Order order) {
       //Attempt to add the customerId to the activeCustomerRegistry set.
        boolean isUniqueCustomer = activeCustomerRegistry.add(order.getCustomerId());

        if(!isUniqueCustomer){
            throw new DuplicateOrderException("Rejected order from customer " + order.getCustomerId() + " as they already have an active order in the fulfilment queue.");
        }

        processingQueue.add(order);
    }

    // Method to remove an order from the queue and the active customer registry
    public void removeOrder(Order order) {
        processingQueue.remove(order);
        activeCustomerRegistry.remove(order.getCustomerId());  }



}
