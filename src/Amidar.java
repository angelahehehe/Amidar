import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;


class Amidar extends JPanel implements Runnable, KeyListener
{
    private boolean[] keys;
    private int x = 20;
    private int y = 90;
    private double cellW;
    private double cellH;


    private char[][] maze;


    private int score = 0;
    private int highScore = 10000;
    //step 2 - define a Player
    private Player player;
    private int moveTimer;






    public Amidar()    {
        setBackground(Color.BLACK);


        keys = new boolean[5];


        Maze m = new Maze();
        try
        {
            m.run();
        }
        catch (Exception e)
        {
        }
        maze = m.maze;




        player = new Player(199, 150);







        addKeyListener( this );
        setFocusable( true );
        new Thread(this).start();
    }




    // all drawing and game logic goes here
    public void paint( Graphics window )
    {
        // black background
        window.setColor(Color.BLACK);
        window.fillRect(0, 0, getWidth(), getHeight());






        cellW = (getWidth() - 40) / 300.0;
        cellH = (getHeight() - 90 - 60) / 200.0;


        window.setColor(Color.RED);




        for (int c = 0; c < 300; c += 50)
        {
            window.fillRect(screenX(c), y - 15, (int)cellW + 1, screenY(200) - y + 30);
        }




        for (int r = 0; r < 200; r++)
        {
            for (int c = 0; c < 300; c++)
            {
                if (maze[r][c] == '_')
                {
                    window.fillRect(screenX(c), screenY(r), (int)cellW + 1, (int)cellH + 1);
                }
            }
        }






        moveTimer++;
        if (moveTimer % 2 == 0)
        {
            // left arrow is pressed
            if (keys[1])
            {
                player.move(maze, 0, -1);
            }
            // right arrow is pressed
            else if (keys[2])
            {
                player.move(maze, 0, 1);
            }
            // up arrow is pressed
            else if (keys[3])
            {
                player.move(maze, -1, 0);
            }
            // down arrow is pressed
            else if (keys[4])
            {
                player.move(maze, 1, 0);
            }
        }


        int px = screenX(player.getCol()) + (int)(cellW / 2);
        int py = screenY(player.getRow()) + (int)(cellH / 2);
        player.draw(window, px, py);




        // score area at the top
        if (score > highScore)
        {
            highScore = score;
        }
        window.setFont(new Font("Monospaced", Font.BOLD, 24));
        window.setColor(Color.CYAN);
        window.drawString("1UP", 60, 30);
        window.drawString("HIGH SCORE", 300, 30);
        window.setColor(Color.WHITE);
        window.drawString("" + score, 60, 60);
        window.drawString("" + highScore, 330, 60);




        window.setColor(Color.GREEN);
        window.drawString("LEVEL 1", 40, getHeight() - 15);






    }




    public int screenX(int col)
    {
        return x + (int)(col * cellW);
    }


    public int screenY(int row)
    {
        return y + (int)(row * cellH);
    }




    public void keyPressed(KeyEvent e)
    {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) keys[0] = true;
        if (e.getKeyCode() == KeyEvent.VK_LEFT)  keys[1] = true;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) keys[2] = true;
        if (e.getKeyCode() == KeyEvent.VK_UP)    keys[3] = true;
        if (e.getKeyCode() == KeyEvent.VK_DOWN)  keys[4] = true;
    }


    public void keyReleased(KeyEvent e)
    {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) keys[0] = false;
        if (e.getKeyCode() == KeyEvent.VK_LEFT)  keys[1] = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) keys[2] = false;
        if (e.getKeyCode() == KeyEvent.VK_UP)    keys[3] = false;
        if (e.getKeyCode() == KeyEvent.VK_DOWN)  keys[4] = false;
    }


    public void keyTyped(KeyEvent e) { }


    public void run()
    {
        try
        {
            while( true )
            {
                Thread.sleep( 10 );
                repaint();
            }
        }
        catch( Exception e )
        {
        }
    }
}
