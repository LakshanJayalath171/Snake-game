import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.random.*;
import javax.swing.*;

public class SnakeGame extends JPanel{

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

//    snake
    Tile snakeHead;

//    food
    Tile food;



    //game logic
    Timer gameLoop;

    SnakeGame(int bordWidth,int bordHeight){
        this.bordHeight = bordHeight;
        this.bordWidth = bordWidth;

        setPreferredSize(new Dimension(bordWidth,bordHeight));
        setBackground(Color.BLACK);

        snakeHead = new Tile(5,5);
        food = new Tile(10,10);
        random = new Random();
        placeFood();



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
//        snake
        g.setColor(Color.green);
        g.fillRect(snakeHead.x*tileSize,snakeHead.y*tileSize , tileSize,tileSize);

//        food
        g.setColor(Color.red);
        g.fillRect(food.x*tileSize,food.y*tileSize,tileSize, tileSize);

    }

    //place food
    public void placeFood(){
        food.x = random.nextInt(bordWidth/tileSize);
        food.y = random.nextInt(bordHeight/tileSize);
    }

}
