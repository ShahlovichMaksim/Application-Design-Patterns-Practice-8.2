import java.util.logging.Logger;

public class InternalDeliveryService implements IInternalDeliveryService {
    private static final Logger log = Logger.getLogger("Internal");

    @Override public void deliverOrder(String orderId) {
        log.info("Доставка: " + orderId);
        System.out.println("[Internal] Доставляем заказ: " + orderId);
    }
    @Override public String getDeliveryStatus(String orderId) {
        log.info("Статус: " + orderId);
        return "[Internal] Заказ " + orderId + ": В пути";
    }
    @Override public double calculateCost(String orderId) { return 500.0; }
}