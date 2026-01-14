package in.Vanshcoding;

public class TestAbstraction {
    public static void main(String[] args) {
        // sVehicleAbstraction veh = new VehicleAbstraction(2);
        final CarAbstraction car = new CarAbstraction();
        car.commute();
    }

}
