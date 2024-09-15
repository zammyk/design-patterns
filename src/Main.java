import creational.prototype.Circle;
import creational.prototype.Rectangle;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.setHeight(1);
        rectangle.setWidth(1);
        rectangle.setX(0);
        rectangle.setY(0);
        rectangle.setColor("Blue");

        Rectangle anotherRectangle = (Rectangle) rectangle.clone();
        System.out.println(anotherRectangle.getColor());
        System.out.println(anotherRectangle.getWidth());

        Circle circle = new Circle();
        circle.setX(0);
        circle.setY(100);
        circle.setColor("RED");
        circle.setRadius(10);

        Circle anotherCircle = (Circle) circle.clone();
        circle.setRadius(-10);
        System.out.println(circle.getRadius());
        System.out.println(anotherCircle.getRadius());
    }
}