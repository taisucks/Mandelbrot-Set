import javax.swing.*;
import java.awt.*;
public class fractalPanel extends JPanel{
    double minX;
    double minY;
    double maxX;
    double maxY;
    int depth;
    fractalPanel(){
        this.setPreferredSize(new Dimension(400, 400));
        this.maxX=2;
        this.maxY=2;
        this.minX=-2;
        this.minY=-2;
        this.depth=100;
    }
    fractalPanel(double minX, double minY, double maxX, double maxY, int depth){
        this.setPreferredSize(new Dimension(400, 400));
        this.minX=minX;
        this.minY=minY;
        this.maxX=maxX;
        this.maxY=maxY;
        this.depth=depth;
    }
    
    public void paint(Graphics g){
        // Graphics object to draw 2D graphics
        Graphics2D g2d = (Graphics2D)g;
        g.setColor(Color.BLACK);
        // Y Axis
        g2d.drawLine(200, 0, 200, 400);
        g2d.drawString(maxY+"i", 201, 10);
        g2d.drawString(minX+"", 2, 212);
        // X Axis
        g2d.drawLine(0, 200, 400, 200);
        g2d.drawString(minY+"i", 201, 399);
        g2d.drawString(maxX+"", 404-Double.toString(maxX).length()*8, 212);
        // Depth
        g2d.drawString("Depth: "+depth, 0, 10);
        for(int i=0;i<400;i++){
            for(int ii=0;ii<400;ii++){
                // Checks if each coordinate on the 400x400 panel 
                // from (minX, minY) to (maxX, maxY) is part of the mandelbrot set
                if(mandelbrotIterate(i*((maxX-minX)/400.0)+minX, ii*((maxY-minY)/400.0)+minY, depth)){
                    // Draws one pixel if the coordinate is part of the mandelbrot set
                    g2d.drawRect(i, ii, 1, 1);
                }
            }
        }
    }
    // Iterative definition of the mandelbrot set
    // Returns true if the coordinates are part of the mandelbrot set
    // c and ci are the x and y coordinates where c is real and ci is imaginary
    public static boolean mandelbrotIterate(double c, double ci, int depth){
        /* Recursive equation for mandelbrot set: 
         * Zn+1 = Z^2n+c
         * c is a number on the complex plane (a+bi)
         * If Z is greater than 2 or less than -2, the point is not part of the set
         * If Z stays within -2 and 2, it is part of the mandelbrot set
         * Ex c=1+0i:
         * Z0=0
         * Z1=0^2+1=1
         * Z2=1^2+1=2
         * Z3=2^2+1=5 Z3>2 so (1, 0) is not in the mandelbrot set
         */
        // Since Z is a complex number, it will be represented as real (Z) and complex (Zi)
        double z = 0;
        double zi = 0;
        // Buffer
        double buff = 0;
        for(int i=0;i<depth;i++){
            // Calculating Z^2 by factoring the real and complex parts
            // (a+bi)^2 = a^2+2abi-b^2 (i^2=-1)
            // Real: a^2-b^2 (+c)
            // Imaginary: 2abi (+ci)
            buff=z*z-zi*zi+c;
            zi=2*zi*z+ci;
            z=buff;
            // Checks if Z is still within bounds
            if(z>2||zi>2||z<-2||zi<-2){
                return false;
            }
        }
        return true;
    }
    // Recursive definition of mandelbrot set, takes much more memory and is slower
    // Overloaded/Starting method
    public static boolean mandelbrotRecur(double c, double ci, int depth){
        return mandelbrotRecur(0, 0, c, ci, depth);
    }
    public static boolean mandelbrotRecur(double z, double zi, double c, double ci, int depth){
        if(depth==0){
            return true;
        }
        double buff=z*z-zi*zi+c;
        zi=2*zi*z+ci;
        z=buff;
        depth--;
        if(z>2||zi>2||z<-2||zi<-2){
            return false;
        }
        return true&&mandelbrotRecur(z, zi, c, ci, depth);
    }
    // Accessor methods
    public double getMinX(){return minX;}
    public double getMinY(){return minY;}
    public double getMaxX(){return maxX;}
    public double getMaxY(){return maxY;}
    public void setDepth(int depth){
        this.depth = depth;
    }
}

