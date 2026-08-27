public class Circle extends Shape{

    public double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // A = 3.14 * r^2
    public double calculateArea(){
        double cArea = 0;
        double raduseSquared = radius * radius;
        cArea = 3.14 * raduseSquared;
        return cArea;
    }
    // C = 2 * 3.14 * r
    public double calculateCircumference(){
        double circum = 2 * 3.14 * radius;
        return circum;
    }


}
