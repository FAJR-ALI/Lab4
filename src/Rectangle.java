public class Rectangle extends Shape{

    public double height ;
    public double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    // A = H * W
    public double calculateArea(){
        double recArea = height * width;
        return recArea;
    }

    // P = 2 * (H + W)
    public double calculateCircumference(){
        double sumHW = height + width;
        double perimeter = 2 * sumHW;
        return perimeter;
    }
}
