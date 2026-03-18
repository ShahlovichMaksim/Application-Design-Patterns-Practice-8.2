import java.util.logging.Logger;

public class LogisticsAdapterA implements IInternalDeliveryService {
    private final ExternalLogisticsServiceA svc;
    private static final Logger log = Logger.getLogger("AdapterA");

    public LogisticsAdapterA(ExternalLogisticsServiceA svc) { this.svc = svc; }

    @Override public void deliverOrder(String orderId) {
        try {
            int itemId = Integer.parseInt(orderId.replaceAll("", ""));
            log.info("[AdapterA] shipItem(" + itemId + ")");
            svc.shipItem(itemId);
        } catch (NumberFormatException e) {
            log.warning("[AdapterA] Некорректный orderId='" + orderId + "', используем hashCode");
            svc.shipItem(Math.abs(orderId.hashCode()) % 10000);
        }
    }
    @Override public String getDeliveryStatus(String orderId) {
        int id = Math.abs(orderId.hashCode()) % 10000;
        log.info("[AdapterA] trackShipment(" + id + ")");
        return svc.trackShipment(id);
    }
    @Override public double calculateCost(String orderId) {
        return svc.getShippingCost(Math.abs(orderId.hashCode()) % 10000);
    }
}