Public class Ball {
private int x;
private int y;
private int changeX;
private int changeY;
private int size;
private int speed;
private Color color; 

public Ball(int x, int y, int changeX, int changeY, int speed, Color color, int size) {
        this.x = x;
        this.y = y;
        this.changeX = changeX;
        this.changeY = changeY;
        this.speed = speed;
        this.color = color;
        this.size = size;
    }


   public void makeBall(Graphics g){
    g.setColor(color);
    
    g.fillOval(x, y, size, size);

   }

   public void moveBall {
    x+= changeX;
    y+= changeY;
   }


}