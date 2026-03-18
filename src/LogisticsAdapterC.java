import java.util.logging.Logger;
public class LogisticsAdapterC implements IInternalDeliveryService {
    private final ExternalLogisticsServiceC svc;
    private final int defaultWeight;
    private static final Logger log = Logger.getLogger("AdapterC");

    public LogisticsAdapterC(ExternalLogisticsServiceC svc, int defaultWeight) {
        this.svc = svc; this.defaultWeight = defaultWeight;
    }
    @Override public void deliverOrder(String orderId) {
        log.info("[AdapterC] dispatchCargo");
        svc.dispatchCargo(orderId, defaultWeight);
    }
    @Override public String getDeliveryStatus(String orderId) {
        log.info("[AdapterC] cargoStatus");
        return svc.cargoStatus(orderId);
    }
    @Override public double calculateCost(String orderId) {
        return svc.costByWeight(defaultWeight);
    }
}