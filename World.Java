import javax.swing.*;
Public class World {
 
 static JFrame f = new JFrame("Pong");
 private Ball ball = new Ball(int x, int y, int changeX, int changeY, int speed, Color color, int size);
}

public static void main(String[] args) {

		//make it so program exits on close button click
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

		//the size of the game will be 480x640, the size of the JFrame needs to be slightly larger
        f.setSize(650,495);

		//show the window
        f.setVisible(true);

        while(true) {
         

        }
	}