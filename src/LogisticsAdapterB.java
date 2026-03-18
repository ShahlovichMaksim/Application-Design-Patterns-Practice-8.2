import java.util.logging.Logger;
public class LogisticsAdapterB implements IInternalDeliveryService {
    private final ExternalLogisticsServiceB svc;
    private static final Logger log = Logger.getLogger("AdapterB");

    public LogisticsAdapterB(ExternalLogisticsServiceB svc) { this.svc = svc; }

    @Override public void deliverOrder(String orderId) {
        String pkg = "ORDER:" + orderId;
        log.info("[AdapterB] sendPackage(" + pkg + ")");
        svc.sendPackage(pkg);
    }
    @Override public String getDeliveryStatus(String orderId) {
        String code = "TRK-" + orderId;
        log.info("[AdapterB] checkPackageStatus(" + code + ")");
        return svc.checkPackageStatus(code);
    }
    @Override public double calculateCost(String orderId) {
        return svc.estimateCost("ORDER:" + orderId);
    }
}