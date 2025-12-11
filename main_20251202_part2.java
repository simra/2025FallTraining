//import java.util.Scanner;
import java.util.Random;

class Robot  {
    String name;
    Vector2D position;

    Robot() {
        name = "<unitialized>";
        position = new Vector2D();
    }

    Robot(String _name, Vector2D _position) {
        name = _name;
        position = _position;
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


class Main20251202 {
    
    public static void main_20251202(String[] args) {
        //Scanner myScanner = new Scanner(System.in);
        Random myRNG = new Random();

        Robot myRobot = new Robot("R2D2", new Vector2D(10, 2));
        myRobot.sayHi();

        Robot anotherRobot = new Robot();
        anotherRobot.name = "C3P0";
        anotherRobot.position = new Vector2D();
        anotherRobot.sayHi();

        anotherRobot.position.x = 3.14159f;
        anotherRobot.sayHi();

        Robot oneMoreRobot = myRobot;
        oneMoreRobot.sayHi();
        oneMoreRobot.name = "BB8";
        oneMoreRobot.sayHi();
        myRobot.sayHi();

        Robot lastRobot = new Robot();
        lastRobot.sayHi();
    }

}