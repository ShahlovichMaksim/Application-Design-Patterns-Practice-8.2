public class Main {
    public static void main(String[] args) {
        String orderId = "ORD-1042";

        for (DeliveryServiceFactory.ServiceType type :
                DeliveryServiceFactory.ServiceType.values()) {
            System.out.println("\nСлужба: " + type );
            IInternalDeliveryService svc = DeliveryServiceFactory.create(type);
            svc.deliverOrder(orderId);
            System.out.println(svc.getDeliveryStatus(orderId));
            System.out.printf("Стоимость: %.2f тг.%n", svc.calculateCost(orderId));
        }

        System.out.println("\nОбработка ошибок: ");
        IInternalDeliveryService a = DeliveryServiceFactory.create(
                DeliveryServiceFactory.ServiceType.EXTERNAL_A);
        a.deliverOrder("");         // пустой orderId
        a.deliverOrder("ABC-XYZ"); // нечисловой orderId
    }
}