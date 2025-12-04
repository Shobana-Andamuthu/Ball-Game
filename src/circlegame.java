
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

class ballgame extends Frame implements MouseMotionListener,WindowListener{
    int circlex=200,circley=200,circleradius=20;

    ballgame()
    {
        addMouseMotionListener(this);
        addWindowListener(this);

        setSize(400,400);
        setTitle("Ball game");
        setVisible(true);
    }

    public void paint(Graphics g)
    {
        super.paint(g);
        g.setColor(new Color(20, 20, 20));
        g.fillRect(0, 0, getWidth(), getHeight());

        // Evening sun (orange-yellow)
        Color eveningSun = new Color(255, 140, 0); // Deep orange
        g.setColor(eveningSun);
        g.fillOval(circlex, circley, 2 * circleradius, 2 * circleradius);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        if(x<circlex+circleradius)
        {
            circlex++;
        }
        if(x>circlex+circleradius)
        {
            circlex--;
        }
        if(y<circley+circleradius)
        {
            circley++;
        }
        if(y>circley+circleradius)
        {
            circley--;
        }
        repaint();
    }

    @Override
    public void windowOpened(WindowEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);

    }

    @Override
    public void windowClosed(WindowEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void windowIconified(WindowEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void windowActivated(WindowEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        // TODO Auto-generated method stub

    }



}
public class circlegame {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        ballgame b1 = new ballgame();

    }

}