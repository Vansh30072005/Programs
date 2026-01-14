package in.Vanshcoding;

public class Circle extends Shape {

    private final double radiusInCms;

    public Circle(double radiusInCms) {
        this.radiusInCms = radiusInCms;
    }

    public double getRadiusInCms() {
        return radiusInCms;
    }

    @Override
    public double calculateArea() {
        // TODO Auto-generated method stub
        return Math.PI * Math.pow(radiusInCms, 2);
    }

}
