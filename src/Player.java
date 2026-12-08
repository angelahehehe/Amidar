import java.awt.*;


public class Player
{
    private int row, col;     // where the player is in the maze
    private int dirR, dirC;   // the last direction the player moved


    public Player(int r, int c)
    {
        row = r;
        col = c;
        dirR = 0;
        dirC = 0;
    }


    public int getRow() { return row; }
    public int getCol() { return col; }


    // true if (r, c) is inside the maze and is track
    private boolean isTrack(char[][] maze, int r, int c)
    {
        if (r < 0 || r >= maze.length || c < 0 || c >= maze[0].length)
        {
            return false;
        }
        return maze[r][c] == '_';
    }




    public void move(char[][] maze, int dr, int dc)
    {
        if (isTrack(maze, row + dr, col + dc))
        {
            row = row + dr;
            col = col + dc;
            dirR = dr;
            dirC = dc;
        }
        else if (isTrack(maze, row + dirR, col + dirC))
        {
            row = row + dirR;
            col = col + dirC;
        }
    }


    public void draw(Graphics window, int x, int y)
    {
        window.setColor(Color.YELLOW);
        window.fillOval(x - 8, y - 8, 16, 16);
    }
}
