package in.Vanshcoding;

public abstract class VehicleAbstraction implements Transport {

    private int noOfTires;

    public abstract void makeStartSound();

    @Override
    public void getSetGo() {
        // TODO Auto-generated method stub
        System.out.println("going to a place...");
    }

    public VehicleAbstraction(int noOfTires) {
        this.noOfTires = noOfTires;
    }

    public int getNoOfTires() {
        return noOfTires;
    }

    public void setNoOfTires(int noOfTires) {
        this.noOfTires = noOfTires;
    }

    public void commute() {
        System.out.println("going.....");
    }

}
