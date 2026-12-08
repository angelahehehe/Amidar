import javax.swing.*;


public class AmidarRunner extends JFrame
{
    private static final int WIDTH = 820;
    private static final int HEIGHT = 640;


    public AmidarRunner()
    {
        super("Amidar");
        setSize(WIDTH, HEIGHT);
        getContentPane().add(new Amidar());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


    public static void main(String[] args)
    {
        new AmidarRunner();
    }
}
