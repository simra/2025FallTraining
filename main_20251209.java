//import java.util.Scanner;
//import java.util.Random;

class Robot  {
    String name;
    private Vector2D position;
    private static String fieldName = "<unknown>"; 

    public static void setFieldName(String fieldName) {
        Robot.fieldName = fieldName;
    }

    Robot() {
        name = "<unitialized>";
        position = new Vector2D();
    }

    Robot(String _name, Vector2D _position) {
        name = _name;
        position = _position;
    }

    Vector2D getPosition() {
        return position;
    }

    void setPosition(Vector2D newPosition) {
        position = newPosition;
    }

    void sayHi() {
        System.out.println("Hi, I'm "+name+" and I'm at "+ position+ " on field "+fieldName);
    }

}

class Vector2D {
    float x;
    float y;

    Vector2D() {
        x=0;
        y=0;
    }
    Vector2D(float _x, float _y) {
        x = _x;
        y = _y;
    }

    public String toString() {
        return x + "," + y;
    }
}

class Rectangle {
    float width;
    float height;
    private float area;

    Rectangle(float width, float height) {
        this.width = width;
        this.height = height;
        this.area = this.width * this.height;
    }

    void setArea(float area) throws Exception {
        if (area != width * height) {
            throw new Exception("Invalid area");
        }
        this.area = area;
    }

    float getArea() {
        return area;
    }

}

abstract class Shape  {
    float getArea() { return 0; }
}

class Square extends Shape {
    float sideLength = 0;
    Square(float sideLength) {
        this.sideLength = sideLength;
    }
    public float getArea() {
        return this.sideLength*this.sideLength;
    }
}

class Circle extends Shape {
    float radius = 0;
    Circle(float radius) {
        this.radius = radius;
    }
    public float getArea() {
        return (float) (Math.PI * this.radius * this.radius);
    }
}

class WeirdShape extends Shape {

}

class AnotherWeirdShape extends Shape {
    public float getArea() {
        return super.getArea();
    }
}

enum State  {
    FLIP,
    FLOP,
    NUM_STATES
}

class FlipFlopStateMachine {
    State myState = State.FLIP;

    void toggleState() throws Exception {
       /*  if (myState == State.FLIP) {
            myState = State.FLOP;
        } else if (myState == State.FLOP) {
            myState = State.FLIP;
        } else {
            throw new Exception("InvalidState");
        } */
        switch (myState) {
            case FLIP:
                this.myState = State.FLOP;
                break;
            case FLOP:
                this.myState = State.FLIP;
                break;
            default:
                throw new Exception("InvalidState");
        }

    }
    public String toString() {
        return this.myState.toString();
    }
}



class Main {
    
    public static void main(String[] args) {
        //Scanner myScanner = new Scanner(System.in);
        //Random myRNG = new Random();

        FlipFlopStateMachine myStateMachine = new FlipFlopStateMachine();
        for (int i=0; i<5; i++) {
            try {
                myStateMachine.toggleState();
                System.out.println(myStateMachine);
            }
            catch (Exception e) {
                // should never happen
                System.out.println("strange error");
            }
        }


        Shape shape1 = new Square(10);
        Shape shape2 = new Circle(5);
        Shape shape3 = new WeirdShape();
        Shape shape4 = new AnotherWeirdShape();

        Shape[] myShapeArray = new Shape[] { shape1, shape2, shape3, shape4 };
        for (Shape s : myShapeArray) {
            System.out.println("Shape class: "+s.getClass()+ " Area: "+s.getArea());
        }




        // set the static class member
        Robot.setFieldName("Sammamish");

        Robot myRobot = new Robot("R2D2", new Vector2D(10, 2));
        myRobot.sayHi();

        Robot anotherRobot = new Robot();
        anotherRobot.name = "C3P0";
        anotherRobot.setPosition(new Vector2D());
        anotherRobot.sayHi();

        Robot.setFieldName("International");
        anotherRobot.getPosition().x = 3.141591f;
        anotherRobot.sayHi();
        System.out.println("Another robot's position: "+anotherRobot.getPosition());

        Robot oneMoreRobot = myRobot;
        oneMoreRobot.sayHi();
        oneMoreRobot.name = "BB8";
        oneMoreRobot.sayHi();
        myRobot.sayHi();

        Robot lastRobot = new Robot();
        lastRobot.sayHi();

         // public vs private members

        // static members

        // introduce inheritance

        // intro to state machines
    }

}