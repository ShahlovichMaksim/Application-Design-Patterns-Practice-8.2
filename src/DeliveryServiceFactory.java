public class DeliveryServiceFactory {
    public enum ServiceType { INTERNAL, EXTERNAL_A, EXTERNAL_B, EXTERNAL_C }

    public static IInternalDeliveryService create(ServiceType type) {
        return switch (type) {
            case INTERNAL   -> new InternalDeliveryService();
            case EXTERNAL_A -> new LogisticsAdapterA(new ExternalLogisticsServiceA());
            case EXTERNAL_B -> new LogisticsAdapterB(new ExternalLogisticsServiceB());
            case EXTERNAL_C -> new LogisticsAdapterC(new ExternalLogisticsServiceC(), 10);
        };
    }
}