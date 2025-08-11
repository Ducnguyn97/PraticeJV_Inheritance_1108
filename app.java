import src.Circle;
import src.Rectangle;
import src.Shape;
import src.Square;

public class app {
    public static void main(String[] args) {
       Shape shape = new Shape("red", false);
        System.out.println(shape.toString());
        Circle circle = new Circle(1.0, "blue" , true);
        System.out.println(circle.toString());
        Rectangle rectangle = new Rectangle(2.5,3.8, "red", true);
        System.out.println(rectangle.toString());
        Square square = new Square(5.8, "yellow", true);
        System.out.println(square.toString());
    }
}
