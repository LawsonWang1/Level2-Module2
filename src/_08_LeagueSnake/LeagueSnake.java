package _08_LeagueSnake;

import java.util.ArrayList;

import processing.core.PApplet;

public class LeagueSnake extends PApplet {
    static final int WIDTH = 800;
    static final int HEIGHT = 800;
    
    /*
     * Game variables
     * 
     * Put all the game variables here.
     */
    Segment head;
    int foodX;
    int foodY;
    int direction = UP;
    int pieces = 1;
    ArrayList <Segment> tail = new ArrayList<Segment>();
    /*
     * Setup methods
     * 
     * These methods are called at the start of the game.
     */
    @Override
    public void settings() {
        size(500,500);
    }

    @Override
    public void setup() {
    	head = new Segment(100,100);
    	frameRate(20);
    	dropFood();
        
    }

    void dropFood() {
        // Set the food in a new random location
    	foodX = ((int)random(50)*10);
    	foodY = ((int)random(50)*10);
    }

    /*
     * Draw Methods
     * 
     * These methods are used to draw the snake and its food
     */

    @Override
    public void draw() {
    	
        background(10,160,20);
        drawFood();
        drawSnake();
        drawScore();
        eat();
        move();
    }

    void drawFood() {
        // Draw the food
    	fill(256,0,0);
        rect(foodX,foodY,10,10);
    }

    void drawSnake() {
        // Draw the head of the snake followed by its tail
    	fill(10,90,256);
    	rect(head.x,head.y,10,10);
    	manageTail();
    }

    void drawTail() {
        // Draw each segment of the tail
      for(Segment s: tail) {
    	  rect(s.x,s.y,10,10);
      }
       
    }
    
    void drawScore() {
    	textSize(16);
    	fill(255,255,255,100);
    	text("Score: " + pieces, 5, 20);
    }

    /*
     * Tail Management methods
     * 
     * These methods make sure the tail is the correct length.
     */

    void manageTail() {
        // After drawing the tail, add a new segment at the "start" of the tail and
        // remove the one at the "end"
        // This produces the illusion of the snake tail moving.
    	checkTailCollision();
    	drawTail();
    	tail.add(new Segment(head.x,head.y));
    	tail.remove(0);
    }

    void checkTailCollision() {
        // If the snake crosses its own tail, shrink the tail back to one segment
    	boolean crash = false;
    	for(Segment s: tail) {
      	  if (head.x == s.x && head.y == s.y) {
      		  crash = true;
      		  break;
      	  }
      	  
        }
    	if (crash == true) {
    		tail = new ArrayList<Segment>();
    		pieces = 1;
    	
    	}
    }

    /*
     * Control methods
     * 
     * These methods are used to change what is happening to the snake
     */

    @Override
    public void keyPressed() {
        // Set the direction of the snake according to the arrow keys pressed
        if (keyCode == UP && direction != DOWN) {
        	direction = UP;
        }
        if (keyCode == DOWN && direction != UP) {
        	direction = DOWN;
        }
        if (keyCode == LEFT && direction != RIGHT) {
        	direction = LEFT;
        }
        if (keyCode == RIGHT && direction != LEFT) {
        	direction = RIGHT;
        }
    }

    void move() {
        // Change the location of the Snake head based on the direction it is moving.
        
        if (direction == UP) {
            // Move head up
            head.y -= 10;
        } else if (direction == DOWN) {
            // Move head down
        	head.y += 10;
        } else if (direction == LEFT) {
        	head.x -= 10;
        } else if (direction == RIGHT) {
        	head.x += 10;
        }
        checkBoundaries();
    }

    void checkBoundaries() {
        // If the snake leaves the frame, make it reappear on the other side
        if (head.x < 0) {
        	head.x += 500;
        }
        if (head.x > 500) {
        	head.x -= 500;
        }
        if (head.y < 0) {
        	head.y += 500;
        }
        if (head.y > 500) {
        	head.y -= 500;
        }
    }
  
    void eat() {
        // When the snake eats the food, its tail should grow and more
        // food appear
        if (foodX == head.x && foodY == head.y) {
        	pieces++;
        	dropFood();
        	tail.add(new Segment(head.x,head.y));
        }
    }

    static public void main(String[] passedArgs) {
        PApplet.main(LeagueSnake.class.getName());
    }
}
