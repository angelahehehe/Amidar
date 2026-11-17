import org.w3c.dom.ls.LSOutput;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.io.*;

public class Maze {
    public char[][] maze;
    public void run() throws Exception {
        maze = new char[200][300];
        for (int i = 0; i < maze.length; i++){
            Arrays.fill(maze[i], '0');
            for (int j = 0; j < maze[0].length; j+= 50){
                maze[i][j] = '_';
            }
        }

        for (int b = 10; b < maze.length-1; b += 30){
            recur(b, 0,-1);
        }

        Arrays.fill(maze[0], '_');
        Arrays.fill(maze[maze.length-1] , '_');

        for (char[] c : maze){
            for (char h : c){
                System.out.print(h);
            }
            System.out.println();
        }

    }
    System.out.println("hg");
    public void recur(int r, int c, int control){
        if (c >= maze[0].length){
            return;
        }
        if (maze[r][c] =='0'){
            maze[r][c] = '_';
            recur(r, c+1, control);
        }
        else{
            if (control > 0) {
                int ran = (int) (Math.random() * 11) + 5;
                if (r + ran < 0 || r + ran >= maze.length) {
                    recur(r, c, control * -1);
                } else {
                    recur(r + ran, c + 1, control * -1);
                }
            }
            else{
                int ran = (int) (Math.random() * 11) - 15;
                if (r + ran < 0 || r + ran >= maze.length) {
                    recur(r, c, control * -1);
                } else {
                    recur(r + ran, c + 1, control * -1);
                }
            }
        }
    }
    public static void main(String[] args) throws Exception {
        Maze a = new Maze();
        a.run();
    }
}