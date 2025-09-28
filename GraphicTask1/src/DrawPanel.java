import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawPanel extends JPanel implements ActionListener {

    private final int PANEL_WIDTH;
    private final int PANEL_HEIGHT;
    private final int TIMER_DELAY;
    private Timer timer;
    private Timer fumotimer;
    private int ticksFromStart = 0;
    private boolean isSmall = false;



    private Fumo fumo;
    private Fumo fumo2;
    private Projector projector;
    private DJ dj;



    public DrawPanel(final int width, final int height, final int timerDelay) {
        this.PANEL_WIDTH = width;
        this.PANEL_HEIGHT = height;
        this.TIMER_DELAY = timerDelay;
        timer = new Timer(timerDelay, this);
        fumotimer = new Timer(timerDelay, this);
        timer.start();
        fumotimer.start();

        this.fumo = new Fumo(300, 250, 140, 180, Color.RED);
        this.fumo2 = new Fumo(420, 70, 200, 250, Color.BLUE);
        this.projector=new Projector(800);
        timer= new Timer(500, this);
        fumotimer=new Timer(100, this);
        timer.start();
        fumotimer.start();
        this.dj=new DJ(550, 350);
    }
    public void dance(Fumo fumo){
        if(fumo.getHeight()<200){
            if(ticksFromStart%4==0) {
                fumo.setHeight((int) (fumo.getHeight() * 0.5));
            }
            if(ticksFromStart%4==1) {
                fumo.setHeight((int) (fumo.getHeight() / 0.5));
            }

        } else{
            if(ticksFromStart%4==0) {
                fumo.setHeight((int) (fumo.getHeight() * 0.7));
            }
            if(ticksFromStart%4==1) {
                fumo.setHeight((int) (fumo.getHeight() / 0.7));
            }

        }
    }

    @Override
    public void paint(final Graphics gr) {
        super.paint(gr);
        fumo.draw(gr);
        fumo2.draw(gr);
        projector.draw(gr);
        dj.draw(gr);

    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        if (e.getSource() == fumotimer) {
            dance(fumo);
            dance(fumo2);


            if(ticksFromStart%5==0) {
                projector.updateAnimation();
            }
           /* if(ticksFromStart%4==0) {
                fumo.setHeight((int) (fumo.getHeight() * 0.5));
                fumo2.setHeight((int) (fumo.getHeight() * 0.7));
            }
            if(ticksFromStart%4==1) {
                fumo.setHeight((int) (fumo.getHeight() / 0.5));
                fumo2.setHeight((int) (fumo.getHeight() / 0.7));
            }*/
            ++ticksFromStart;
            repaint();

        }
    }
}
