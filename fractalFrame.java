import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class fractalFrame extends JFrame implements KeyListener{
    // The panel that is shown on the screen
    fractalPanel panel;
    // A layout of panels that allows the cycle of panels
    CardLayout panels;
    // Container containing the panel
    Container cPane;
    int depth = 100;
    fractalFrame(){
        cPane = getContentPane();
        panel = new fractalPanel();
        panels = new CardLayout(); 
        cPane.setLayout(panels); 
        cPane.add("", panel);
        panels.next(cPane);
        this.setSize(400, 400);
        this.addKeyListener(this);
        this.setLocationRelativeTo(null);
        this.setFocusable(true); 
        this.setFocusTraversalKeysEnabled(false);
        this.setVisible(true);
    }
    // Handles all of the pressed keyboard events
    public void keyPressed(KeyEvent e){
        double scaleFactor = (Math.min(panel.getMaxX()-panel.getMinX(), panel.getMaxY()-panel.getMinY()))*0.05;
        double shiftXFactor = (panel.getMaxX()-panel.getMinX())*0.05;
        double shiftYFactor = (panel.getMaxY()-panel.getMinY())*0.05;
        if(e.getKeyChar()=='='){
            // Zooms in, scales the image down
            panel = new fractalPanel(panel.getMinX()+scaleFactor, panel.getMinY()+scaleFactor,
                                     panel.getMaxX()-scaleFactor, panel.getMaxY()-scaleFactor, depth);
        }else if(e.getKeyChar()=='-'){
            // Zooms out, scales the image up
            panel = new fractalPanel(panel.getMinX()-scaleFactor, panel.getMinY()-scaleFactor,
                                     panel.getMaxX()+scaleFactor, panel.getMaxY()+scaleFactor, depth);
        }else if(e.getKeyChar()=='w'){
            // Move up 
            panel = new fractalPanel(panel.getMinX(), panel.getMinY()-shiftYFactor,
                                     panel.getMaxX(), panel.getMaxY()-shiftYFactor, depth);
        }else if(e.getKeyChar()=='a'){
            // Move left
            panel = new fractalPanel(panel.getMinX()-shiftXFactor, panel.getMinY(),
                                     panel.getMaxX()-shiftXFactor, panel.getMaxY(), depth);
        }else if(e.getKeyChar()=='s'){
            // Move down
            panel = new fractalPanel(panel.getMinX(), panel.getMinY()+shiftYFactor,
                                     panel.getMaxX(), panel.getMaxY()+shiftYFactor, depth);
        }else if(e.getKeyChar()=='d'){
            // Move right
            panel = new fractalPanel(panel.getMinX()+shiftXFactor, panel.getMinY(),
                                     panel.getMaxX()+shiftXFactor, panel.getMaxY(), depth);
        }else if(e.getKeyChar()=='q'){
            // Increase depth
            depth +=depth>10?10:1;
            panel.setDepth(depth);
        }else if(e.getKeyChar()=='e'){
            // Decrease Depth
            depth-=depth>10?10:1;
            panel.setDepth(depth);
        }else if(e.getKeyChar()=='r'){
            // Reset
            panel = new fractalPanel();
            depth=0;
        }else{
            return;
        }
        cPane.add("", panel);
        repaint();
        panels.last(cPane);
    }
    // Overridden methods from KeyListener interface
    public void keyReleased(KeyEvent e){}
    public void keyTyped(KeyEvent e){}
}
