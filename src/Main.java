public class Main {
    public static void main(String[] args) {

        System.out.println("Circle Obj");
        Circle c1 = new Circle(3);
        System.out.println("The Area of the Circle = " + c1.calculateArea());
        System.out.println("The Circumference of the Circle = " + c1.calculateCircumference());
        System.out.println();
        System.out.println("-------------------------------------------------");
        System.out.println("Rectangle Obj");
        Rectangle r1 = new Rectangle(4.5, 6);
        System.out.println("The area of the Rectangle = " + r1.calculateArea());
        System.out.println("The Perimeter of the Rectangle = " + r1.calculateCircumference());
        System.out.println();
        System.out.println("-------------------------------------------------");
        System.out.println("Triangle Obj");
        Triangle t1 = new Triangle(4, 5);
        System.out.println("The area of the Tringle = " + t1.calculateArea());
        System.out.println("The perimeter of the Tringle = " + t1.calculateCircumference());

    }
}