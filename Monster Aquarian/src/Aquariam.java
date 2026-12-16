import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries



//*******************************************************************************
// Class Definition Section

public class Aquariam implements Runnable {

    //Variable Definition Section
    //Declare the variables used in the program
    //You can set their initial values too

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;

    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;

    public BufferStrategy bufferStrategy;
    public Image PogeyPic;
    public Image OceanPic;
    public Image TunaPic;
    public Image FishermenPic;
    //Declare the objects used in the program
    //These are things that are made up of more than one variable type


    public Tuna fish1;
    public Pogey fish2;
public Fishermen man3;

    public int randomNumber;
    // Main method definition
    // This is the code that runs first and automatically
    public static void main(String[] args) {
        Aquariam ex = new Aquariam();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }


    // Constructor Method
    // This has the same name as the class
    // This section is the setup portion of the program
    // Initialize your variables and construct your program objects here.
    public Aquariam() {

        setUpGraphics();
        randomNumber = (int)(Math.random() *10) +1;
        //variable and objects
        //create (construct) the objects needed for the game and load up
        TunaPic = Toolkit.getDefaultToolkit().getImage("tuna.jpeg"); //load the picture
        OceanPic = Toolkit.getDefaultToolkit().getImage("Ocean.jpg"); //load the picture
        PogeyPic = Toolkit.getDefaultToolkit().getImage("pogey.png"); //load the picture
        FishermenPic = Toolkit.getDefaultToolkit().getImage("Fishermen.png"); //load the picture

        fish1  = new Tuna(10,100);
        fish2 = new Pogey((int) (Math.random() *900), (int) (Math.random() *600));
man3 = new Fishermen(50,150);


        System.out.println(fish1.dx);
        fish1.dx = 25;
        fish2.dy = randomNumber;

        //todo: give astro2 a random number between [1,10]



    }// BasicGameApp()


//*******************************************************************************
//User Method Section
//
// put your code to do things here.

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {

        //for the moment we will loop things forever.
        while (true) {

            moveThings();  //move all the game objects
            render();  // paint the graphics
            pause(20); // sleep for 10 ms
        }
    }


    public void moveThings()
    {
        crashing();
        //calls the move( ) code in the objects
        fish1.move();
        fish2.move();
        man3.move();




    }

    public void crashing(){
        if(fish1.hitbox.intersects(fish2.hitbox)){
            System.out.println("crash");
            System.out.println(fish1.isCrashing);
            fish1.dx = -fish1.dx;
            fish2.dx = -fish2.dx;

            fish1.height = fish1.height+100;

            fish1.isCrashing = true; //put at the bottom of method

        }


        if(!fish1.hitbox.intersects(fish2.hitbox)){ //! means it isnt happening

            fish1.isCrashing = false;

        }

    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ){
        //sleep
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {

        }
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");

    }


    //paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        //start coding here




        //draw the image of the astronaut
        g.drawImage(OceanPic, 0,0, WIDTH, HEIGHT, null);

        if(fish2.isAlive == true) {
            g.drawImage(PogeyPic, fish2.xpos, fish2.ypos, fish2.width, fish2.height, null);

        }

        g.drawImage(TunaPic, fish1.xpos, fish1.ypos, fish1.width, fish1.height, null);
        g.drawImage(PogeyPic, fish2.xpos, fish2.ypos, fish2.width, fish2.height, null);
        g.drawImage(FishermenPic, man3.xpos, man3.ypos, man3.width, man3.height, null);

        g.dispose();

        bufferStrategy.show();
    }
}