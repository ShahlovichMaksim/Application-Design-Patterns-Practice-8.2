public class ExternalLogisticsServiceB {
    public void sendPackage(String packageInfo) {
        System.out.println("[ServiceB] Отправка: " + packageInfo);
    }
    public String checkPackageStatus(String trackingCode) {
        return "[ServiceB] Код " + trackingCode + ": Транзит";
    }
    public double estimateCost(String packageInfo) { return 420.0; }
}