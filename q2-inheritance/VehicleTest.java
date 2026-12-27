public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 4, "Legon to Circle"),
            new Taxi("GT-2345-24", 10, true),
            new Taxi("GT-2346-24", 10, false),
            new IntercityBus("AS-3456-24", 50, 20, "Campus Express"),
            new VipBus("AS-4567-24", 35, 20, "Campus Express", true)
        };
        double[] expected = {20, 48, 40, 50, 75};
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            double fare = v.calculateFare(20);
            if (Math.abs(fare - expected[i]) > 0.001) throw new AssertionError(v.getDetails());
            System.out.printf(java.util.Locale.ROOT, "%s | %s | 20 km: GHS %.2f%n",
                    v.getClass().getSimpleName(), v.getDetails(), fare);
        }
    }
}
