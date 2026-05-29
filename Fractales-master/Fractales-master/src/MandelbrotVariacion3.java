/******************************************************************************
 *  Compilation:  javac Mandelbrot.java
 *  Execution:    java Mandelbrot xc yc size
 *  Dependencies: StdDraw.java
 *
 *  Plots the size-by-size region of the Mandelbrot set, centered on (xc, yc)
 *
 *  % java Mandelbrot -0.5 0 2
 *
 ******************************************************************************/
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
 
public class MandelbrotVariacion3 extends JFrame {
 
    private final int MAX_ITER = 700;
    private final double ZOOM = 140;
    private BufferedImage I;
    private double zx, zy, cX, cY, tmpRe, tmpIm;
 
    public MandelbrotVariacion3() {
        super("Variacion: z = z^4 + 1/c");
        setBounds(100, 100, 1260, 800);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        I = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < getHeight(); y++) {
            for (int x = 0; x < getWidth(); x++) {
                zx = zy = 0;
                cX = (x - getWidth() / 2.0) / ZOOM;
                cY = (y - getHeight() / 2.0) / ZOOM;
                // 1/c = (cX - i*cY) / (cX^2 + cY^2)
                double den = cX * cX + cY * cY;
                if (den < 1e-12) den = 1e-12;
                double invCX = cX / den;
                double invCY = -cY / den;
                int iter = MAX_ITER;
                while (zx * zx + zy * zy < 4 && iter > 0) {
                    // z^4 = (x^4 - 6x^2y^2 + y^4) + i(4x^3y - 4xy^3)
                    double zx2 = zx * zx;
                    double zy2 = zy * zy;
                    tmpRe = zx2 * zx2 - 6.0 * zx2 * zy2 + zy2 * zy2 + invCX;
                    tmpIm = 4.0 * zx * zy * (zx2 - zy2) + invCY;
                    zx = tmpRe;
                    zy = tmpIm;
                    iter--;
                }
                int color = (iter == 0) ? 0x000000 : 0xF1F46A;
                I.setRGB(x, y, color);
            }
        }
    }
 
    @Override
    public void paint(Graphics g) {
        g.drawImage(I, 0, 0, this);
    }
 
    public static void main(String[] args) {
        new MandelbrotVariacion3().setVisible(true);
    }
}