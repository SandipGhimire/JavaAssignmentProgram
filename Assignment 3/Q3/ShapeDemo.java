interface Drawable {
    void draw();
}

abstract class Shape {
    protected String color; 

    public Shape(String color) {
        this.color = color;
    }

    public abstract double area();

    public final void showColor() {
        System.out.println("Color: " + color);
    }
}

class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle with radius " + radius);
    }

    class CircleSpecification {
        public void printSpecs() {
            System.out.println("Circle Specification -> Radius: " + radius +
                    ", Area: " + String.format("%.2f", area()) +
                    ", Diameter: " + (radius * 2));
        }
    }
}

class Rectangle extends Shape implements Drawable {
    private double length;
    private double width;

    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle with length " + length + " and width " + width);
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle("Red", 5.0);
        shapes[1] = new Rectangle("Blue", 4.0, 6.0);
        shapes[2] = new Circle("Green", 2.5);

        System.out.println("===== Runtime Polymorphism: Shape Array =====\n");
        for (Shape s : shapes) {
            s.showColor();
            System.out.println("Area: " + String.format("%.2f", s.area()));

            if (s instanceof Drawable) {
                Drawable d = (Drawable) s;
                d.draw();
            }

            if (s instanceof Circle) {
                Circle c = (Circle) s;
                Circle.CircleSpecification spec = c.new CircleSpecification();
                spec.printSpecs();
            } else if (s instanceof Rectangle) {
                System.out.println("This shape is a Rectangle instance.");
            }

            System.out.println("-------------------------------");
        }
    }
}
