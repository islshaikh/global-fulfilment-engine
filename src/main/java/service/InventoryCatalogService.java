package service;

import jakarta.annotation.PostConstruct;
import model.Product;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


//how @service create a singleton object of the class and register it in spring container
@Service
public class InventoryCatalogService {
    
    private static final Logger log = LoggerFactory.getLogger(InventoryCatalogService.class);
    
    //Thread safe HashMap implementation optimized for multi-threaded environments. It allows concurrent read and write operations without locking the entire map, making it suitable for scenarios where multiple threads may access and modify the product catalog simultaneously.
    private final Map<String, Product> inventoryMap = new ConcurrentHashMap<>();
    
    
    @PostConstruct //lifecycle hook execution logic on startup
    public void initializeCatalog() {
        // Initialize the inventory catalog with some sample products
        Product product1 = new Product("SKU001", "Product 1", 10.99, 100);
        Product product2 = new Product("SKU002", "Product 2", 15.49, 50);
        Product product3 = new Product("SKU003", "Product 3", 7.99, 200);

        inventoryMap.put(product1.getSku(), product1);
        inventoryMap.put(product2.getSku(), product2);
        inventoryMap.put(product3.getSku(), product3);

        log.info("Inventory catalog initialized with sample products.");
    }

    //O(1) Constant time complexity for retrieval by SKU
    public Product getProductBySku(String sku) {
        return inventoryMap.get(sku);
    }

    //High - performance conditional assighments safeguarding existing records
    public void addNewProductSafely(Product newProduct) {
        inventoryMap.putIfAbsent(newProduct.getSku(), newProduct);
    }

    // Synchronized method to update stock count safely
    public synchronized boolean deductStock(String sku, int quantity) {
        Product product = inventoryMap.get(sku);
        if (product != null && product.getStockCount() >= quantity) {
            product.setStockCount(product.getStockCount() - quantity);
            return true;
        }
        return false;
    }

    //Diagnostic method to log current inventory state
    public void logCurrentInventory() {
        log.info("Current Inventory State:");
        inventoryMap.forEach((sku, product) -> {
            log.info("SKU: {}, Name: {}, Price: {}, Stock Count: {}", sku, product.getProductName(), product.getProductPrice(), product.getStockCount());
        });
    }

}
