import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.random.*;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener,KeyListener{

    private class Tile{
        int x;
        int y;

        Tile(int x,int y){
            this.x = x;
            this.y = y;

        }
    }
    int bordWidth;
    int bordHeight;
    int tileSize = 25;
    boolean gameOver = false;
    int score = 0;


//    snake
    Tile snakeHead;
    ArrayList<Tile>snakeBody;
//    food
    Tile food;

    //game logic
    Timer gameLoop;

    //random
    Random random;

    //veriables for the velocity
    int velocityY;
    int velocityX;



    SnakeGame(int bordWidth,int bordHeight){
        this.bordHeight = bordHeight;
        this.bordWidth = bordWidth;

        setPreferredSize(new Dimension(bordWidth,bordHeight));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);

        snakeHead = new Tile(5,5);
        snakeBody = new ArrayList<Tile>();
        food = new Tile(10,10);
        random = new Random();
        placeFood();



        gameLoop = new Timer(100,this);
        gameLoop.start();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g){
//        grid
//        verticle lines
        for (int i=0;i<bordWidth/tileSize;i++ ){
            g.drawLine(i*tileSize,0,i*tileSize,bordHeight);
        }

//        horizontal lines
        for (int i=0;i<bordHeight/tileSize;i++){
            g.drawLine(0,i*tileSize,bordWidth,i*tileSize);
        }
//        snake head
        g.setColor(Color.green);
        g.fillRect(snakeHead.x*tileSize,snakeHead.y*tileSize , tileSize,tileSize);

        //scorebord
        g.setFont(new Font("Arial",Font.PLAIN,16));

        if(gameOver){
            g.setColor(Color.red);
            g.drawString("Game Over: "+ String.valueOf(score),tileSize-16,tileSize);
        }
        else{
            g.setColor(Color.green);
            g.drawString("Score: "+ String.valueOf(score),tileSize-16,tileSize);
        }

        //snake body
        for(int i=0;i<snakeBody.size();i++){
            Tile snakePart = snakeBody.get(i);
            g.fillRect(snakePart.x*tileSize,snakePart.y*tileSize,tileSize,tileSize);
        }

//        food
        g.setColor(Color.red);
        g.fillRect(food.x*tileSize,food.y*tileSize,tileSize, tileSize);

    }

    //place food
    public void placeFood(){
        food.x = random.nextInt(bordWidth/tileSize);
        food.y = random.nextInt(bordHeight/tileSize);
    }

    //checking collision
    public boolean collision(Tile tile01,Tile tile02){
        return tile01.x == tile02.x && tile01.y == tile02.y;
    }



    //move function
    public void move(){
        //eating food
        if(collision(snakeHead,food)){
            snakeBody.add(new Tile(food.x,food.y));
            placeFood();
            score = score+1;
        }

        //snake body
        for(int i = snakeBody.size()-1;i>=0;i--){
            Tile snakePart = snakeBody.get(i);
            if(i==0){
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            }
            else{
                Tile prevSnakePart = snakeBody.get(i-1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }

        //snake head
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        //gameover conditions
        for (int i = 0 ; i<snakeBody.size();i++){
            Tile snakePart = snakeBody.get(i);
            if(collision(snakeHead,snakePart)){
                gameOver = true;
            }
        }

        if(snakeHead.x*tileSize <0 || snakeHead.y*tileSize <0 || snakeHead.x*tileSize >bordWidth ||snakeHead.y*tileSize>bordHeight ){
            gameOver = true;
        }
    };

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if(gameOver){
            gameLoop.stop();
        }
    }


    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP){
            velocityX = 0;
            velocityY = -1;
        }
        else if(e.getKeyCode() == KeyEvent.VK_DOWN){
            velocityY = +1;
            velocityX = 0;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT){
            velocityX = -1;
            velocityY = 0;
        }
        else if(e.getKeyCode() == KeyEvent.VK_RIGHT){
            velocityX = +1;
            velocityY = 0;
        }
    }
    //Don't need
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}

}
