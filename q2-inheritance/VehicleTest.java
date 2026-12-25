// Name: Ahmed Vida | Student ID: 22480524 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GT-4567-25", 8.0, true),
            new IntercityBus("GC-1111-25", 45, 20.0, "CityLink"),
            new VipBus("GV-2222-25", 30, 30.0, "VIP Jeoun", true)
        };
        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | 20 km fare: GHS %.2f%n", vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
