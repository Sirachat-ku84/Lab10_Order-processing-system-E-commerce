import java.util.List;

import DataModels.*;
import DecoratorPattern.ConcreteDecorators.GiftWrapDecorator;
import DecoratorPattern.ConcreteDecorators.InsuranceDecorator;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import ObserverPattern.ConcreteObservers.EmailService;
import ObserverPattern.ConcreteObservers.InventoryService;
import StrategyPattern.*;
import StrategyPattern.ConcreteStrategies.FixedDiscount;
import StrategyPattern.ConcreteStrategies.PercentageDiscount;


public class TestManual {
    
    public static void main(String[] args) {
        Product apple = new Product("Q0001", "Apple", 1000.0);
        Product banana = new Product("Q0002", "Banana", 500.0);
        Product orange = new Product("Q0003", "Orange", 300.0);
        Order myOder = new Order("ORD-001", List.of(apple, banana, orange), "sirachat.wo@ku.th");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentfactory = new ShipmentFactory();

        OrderProcessor orderProcessor = new OrderProcessor();
        InventoryService inventory = new InventoryService();
        EmailService emailer = new EmailService();
        orderProcessor.register(inventory);
        orderProcessor.register(emailer);

        System.out.println("\n--- 2. Testing Strategy Pattern (Discounts) ---");
        double originalPrince = myOder.getTotalPrice();
        System.out.println("Original Price : " + originalPrince);

        DiscountStrategy tenPercentOff = new PercentageDiscount(10);
        double priceAfterPercentage = calculator.calculateFinalPrice(myOder, tenPercentOff);
        System.out.println("Price with 10% discount : " + priceAfterPercentage);

        DiscountStrategy fiveHundredOff = new FixedDiscount(500);
        double priceAfterFixed = calculator.calculateFinalPrice(myOder, fiveHundredOff);
        System.out.println("Price with 500 THB discount : " + priceAfterFixed);

        System.out.println("\n--- 3. Testing Factory and Decorator Patterns (Shipment) ---");
        // create normal shipment
        Shipment standardShipment = shipmentfactory.createShipment("STANDARD");
        System.out.println("Base Shipment : " + standardShipment.getInfo() + ", Cost : " + standardShipment.getCost());

        // Gift wrapping service
        Shipment giftWrapped = new GiftWrapDecorator(standardShipment);
        System.out.println("Decorated : " + giftWrapped.getInfo() + ", Cost : " + giftWrapped.getCost());

        // warranty product
        Shipment fullyLoaded = new InsuranceDecorator(giftWrapped, myOder);
        System.out.println("Fully Decorated : " + fullyLoaded.getInfo() + ", Cost : " + fullyLoaded.getCost());

        System.out.println("\n--- 4. Printing Final Summary ---");
        double finalPrice = priceAfterPercentage;
        double totalCost = finalPrice + fullyLoaded.getCost();
        System.out.println("Final price after discount : " + finalPrice);
        System.out.println("Final shipment cost : " + fullyLoaded.getCost());
        System.out.println("TOTAL TO PAY : " + totalCost);

        // --- 5. Testing Observer Pattern (Processing Order) ---
        orderProcessor.processOrder(myOder);
    }
}
