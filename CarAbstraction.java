package in.Vanshcoding;

public class CarAbstraction extends VehicleAbstraction {

    private int noOfDoors;

    public CarAbstraction() {
        super(4);
    }

    @Override
    public void makeStartSound() {
        // TODO Auto-generated method stub
        System.out.println("Car starts vroom vroom");
    }

}
