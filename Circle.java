public class Circle {
    private double radius = 1.0;
    private String color = "red";

    public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class TestCircle {
    public static void main(String[] args) {

        Circle c1 = new Circle();
        System.out.println("Bán kính 1: " + c1.getRadius());
        System.out.println("Diện tích 1: " + c1.getArea());

        Circle c2 = new Circle(2.5);
        System.out.println("Bán kính 2: " + c2.getRadius());
        System.out.println("Diện tích 2: " + c2.getArea());
    }
}