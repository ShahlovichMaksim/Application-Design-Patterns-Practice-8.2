public class ExternalLogisticsServiceC {
    public void dispatchCargo(String cargoCode, int weight) {
        System.out.println("[ServiceC] Груз " + cargoCode + " " + weight + "кг");
    }
    public String cargoStatus(String cargoCode) {
        return "[ServiceC] Груз " + cargoCode + ": На таможне";
    }
    public double costByWeight(int weight) { return weight * 12.5; }
}