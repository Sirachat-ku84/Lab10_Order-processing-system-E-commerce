package ObserverPattern.ConcreteObservers;

import DataModels.Order;
import ObserverPattern.OrderObserver;

public class EmailService implements OrderObserver{

    @Override
    public void update(Order order) {
        System.out.println("[Email Service] Confirmation email sent to [" + order.customerEmail() + "] for order: " + order.orderID());
    }
    
}
