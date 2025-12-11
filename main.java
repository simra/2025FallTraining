//import java.util.Scanner;
//import java.util.Random;

class Robot  {
    String name;
    private Vector2D position;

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
        System.out.println("Hi, I'm "+name+" and I'm at "+ position.makeString());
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

    public String makeString() {
        return x + "," + y;
    }
}


class Main {
    
    public static void main(String[] args) {
        //Scanner myScanner = new Scanner(System.in);
        //Random myRNG = new Random();

        Robot myRobot = new Robot("R2D2", new Vector2D(10, 2));
        myRobot.sayHi();

        Robot anotherRobot = new Robot();
        anotherRobot.name = "C3P0";
        anotherRobot.setPosition(new Vector2D());
        anotherRobot.sayHi();

        anotherRobot.getPosition().x = 3.141591f;
        anotherRobot.sayHi();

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