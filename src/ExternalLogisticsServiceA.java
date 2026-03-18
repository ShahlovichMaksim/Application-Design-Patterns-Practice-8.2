public class ExternalLogisticsServiceA {
    public void shipItem(int itemId) {
        System.out.println("[ServiceA] Отправка itemId=" + itemId);
    }
    public String trackShipment(int shipmentId) {
        return "[ServiceA] Отправление " + shipmentId + ": Доставлено";
    }
    public double getShippingCost(int itemId) { return 350.0; }
}