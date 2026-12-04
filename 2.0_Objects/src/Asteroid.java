import java.awt.*;

public class Asteroid {


    //VARIABLE DECLARATION SECTION
    //Here's where you state which variables you are going to use.
    public String name;                //holds the name of the hero
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                    //the speed of the hero in the x direction
    public int dy;                    //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;            //a boolean to denote if the hero is alive or dead.
    public Rectangle hitbox;
    public boolean isCrashing;

    // METHOD DEFINITION SECTION

    // Constructor Definition
    // A constructor builds the object when called and sets variable values.


    //This is a SECOND constructor that takes 3 parameters.  This allows us to specify the hero's name and position when we build it.
    // if you put in a String, an int and an int the program will use this constructor instead of the one above.
    public Asteroid(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = 10;
        dy = 5;
        width = 50;
        height = 50;
        isAlive = true;
        hitbox = new Rectangle(xpos, ypos, width, height);
        isCrashing = false;


    } // constructor

    public void move() {
        wrap();
        xpos = xpos + dx;
        ypos = ypos + dy;
        hitbox = new Rectangle(xpos, ypos, width, height);

    }

    public void wrap() {
        System.out.println(ypos);
        if (ypos > 700) {//bottom wall
            ypos = 0;
            System.out.println(xpos);
        }
            if (xpos > 1000) {
                xpos = 0;

            }
        if (xpos < 0) {
            xpos = 1000;
        }
        if(ypos < 0){
            ypos = 700;
        }
    }
}
