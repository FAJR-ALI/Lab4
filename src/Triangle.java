public class Triangle extends Shape{

    public double height;
    public double base;

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    // Equilateral tringle sides
    // A = base * height / 2
    public double calculateArea(){
        double area = 0;
        area = base * height / 2;
        return  area;
    }

    // P = side 1 + side 2 + side 3
    public double calculateCircumference(){
        double perimetr = base * 3;
        return perimetr;
    }

}
