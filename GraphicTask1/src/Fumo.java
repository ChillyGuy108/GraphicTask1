import org.w3c.dom.css.RGBColor;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;
import java.awt.geom.QuadCurve2D;


import java.awt.*;


public class Fumo {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;
    private Timer timer;
    private int ticksFromStart = 0;

    public Fumo(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setColor(Color color) {
        this.color = color;
    }
    public int getHeight(){
        return height;
    }






    void draw(Graphics gr){
        Graphics2D g=(Graphics2D) gr;
        //head
        g.setColor(new Color(244, 222, 204));
        g.fillOval((int) (this.x-0.15*this.width), (int)(this.y+0.25*this.height),(int)(0.75 * this.width), (int)(0.5 * this.height));
        g.setColor(Color.BLACK);
        g.drawOval((int) (this.x-0.15*this.width), (int)(this.y+0.25*this.height),(int)(0.75 * this.width), (int)(0.5 * this.height));
        //bow
        int centerX = (int) (this.x + (int)(0.75 * this.width) / 2);
        int centerY = (int)(this.y + 0.25 * this.height) + (int)(0.5 * this.height) / 2;
        int radiusX = (int)(0.75 * this.width) / 2;
        int radiusY = (int)(0.5 * this.height) / 2;
        double angle = Math.toRadians(245);
        int startX = (int) (centerX-0.15*this.width + (int)(radiusX * Math.cos(angle)));
        int startY = centerY + (int)(radiusY * Math.sin(angle));
        int endX1 = startX + (int)(0.5*this.height * Math.cos(angle));
        int endY1 = startY + (int)(0.45*this.width * Math.sin(angle));
        int startX2=endX1;
        int startY2=endY1;
        int endY2 = endY1 + (int)(0.6*this.width);


        g.drawLine(startX, startY, endX1, endY1);
        g.drawLine(startX2, startY2, startX2, endY2 );
        g.drawLine(startX2, endY2, startX, startY);


        int shift = (int)(0.3 * this.width);


        int rightStartX = (2 * centerX - startX) - shift;
        int rightEndX1 = (2 * centerX - endX1) - shift;
        int rightStartX2 = (2 * centerX - startX2) - shift;

        g.drawLine(rightStartX, startY, rightEndX1, endY1);
        g.drawLine(rightStartX2, startY2, rightStartX2, endY2);
        g.drawLine(rightStartX2, endY2, rightStartX, startY);


        int[] xPoints = {startX, startX2, startX2};
        int[] yPoints = {startY, startY2, endY2};
        int nPoints = 3;
        g.setColor(this.color);
        g.fillPolygon(xPoints, yPoints, nPoints);
        g.setColor(Color.BLACK);
        g.drawPolygon(xPoints, yPoints, nPoints);


        Polygon triangle = new Polygon();
        triangle.addPoint(rightStartX, startY);
        triangle.addPoint(rightStartX2, startY2);
        triangle.addPoint(rightStartX2, endY2);
        g.setColor(this.color);
        g.fillPolygon(triangle);
        g.setColor(Color.BLACK);
        g.drawPolygon(triangle);
        //skirt
        double topWidthFactor = 0.4;
        double bottomWidthFactor = 0.7;
        double heightFactor = 1.4;

        g.setColor(Color.BLACK);
        g.drawLine((this.x), (int)(this.y + 0.25 * this.height + radiusY * 2),
                (int)(this.x + topWidthFactor * this.width), (int)(this.y + 0.25 * this.height + radiusY * 2));
        g.drawLine(this.x, (int)(this.y + 0.25 * this.height + radiusY * 2),
                (int)(this.x - 0.2 * this.width * heightFactor), (int)(this.y + 0.6 * this.height * heightFactor + radiusY * 2));
        g.drawLine((int)(this.x + topWidthFactor * this.width), (int)(this.y + 0.25 * this.height + radiusY * 2),
                (int)(this.x + bottomWidthFactor * this.width), (int)(this.y + 0.6 * this.height * heightFactor + radiusY * 2));
        g.drawLine((int)(this.x - 0.2 * this.width * heightFactor), (int)(this.y + 0.6 * this.height * heightFactor + radiusY * 2),
                (int)(this.x + bottomWidthFactor * this.width), (int)(this.y + 0.6 * this.height * heightFactor + radiusY * 2));

        Polygon trapezoid = new Polygon();
        trapezoid.addPoint(this.x, (int)(this.y + 0.25 * this.height + radiusY * 2));
        trapezoid.addPoint((int)(this.x + topWidthFactor * this.width), (int)(this.y + 0.25 * this.height + radiusY * 2));
        trapezoid.addPoint((int)(this.x + bottomWidthFactor * this.width), (int)(this.y + 0.6 * this.height * heightFactor + radiusY * 2));
        trapezoid.addPoint((int)(this.x - 0.2 * this.width * heightFactor), (int)(this.y + 0.6 * this.height * heightFactor + radiusY * 2));

        g.setColor(this.color);
        g.fillPolygon(trapezoid);
        g.setColor(Color.BLACK);
        g.drawPolygon(trapezoid);
        //eyes
        g.drawLine((int) (this.x+0.02*this.width), (int)(this.y+0.4*this.height), (int) (this.x+0.12*this.width), (int)(this.y+0.4*this.height));
        g.drawLine((int) (this.x+0.35*this.width), (int)(this.y+0.4*this.height), (int) (this.x+0.45*this.width), (int)(this.y+0.4*this.height));
        int width=(int) (this.x+0.25*this.width)-(int) (this.x+0.15*this.width);
        g.drawArc((int) (this.x+0.02*this.width), (int)(this.y+0.36*this.height), width, (int) (20*this.height*0.0045), 0, -180);
        g.drawArc((int) (this.x+0.35*this.width), (int)(this.y+0.36*this.height), width, (int) (20*this.height*0.0045), 0, -180);



        Shape shape1 = new Path2D.Double();
        ((Path2D.Double) shape1).moveTo(this.x + 0.02 * this.width, this.y + 0.4 * this.height);
        ((Path2D.Double) shape1).lineTo(this.x + 0.12 * this.width, this.y + 0.4 * this.height);
        ((Path2D.Double) shape1).append(new Arc2D.Double(
                this.x + 0.02 * this.width,
                this.y + 0.36 * this.height,
                width,
                20 * this.height * 0.0045,
                0, -180, Arc2D.OPEN), true);
        g.setColor(this.color);

        g.fill(shape1);
        g.draw(shape1);




        Shape shape2 = new Path2D.Double();
        ((Path2D.Double) shape2).moveTo(this.x + 0.35 * this.width, this.y + 0.4 * this.height);
        ((Path2D.Double) shape2).lineTo(this.x + 0.45 * this.width, this.y + 0.4 * this.height);
        ((Path2D.Double) shape2).append(new Arc2D.Double(
                this.x + 0.35 * this.width,
                this.y + 0.36 * this.height,
                width,
                20 * this.height * 0.0045,
                0, -180, Arc2D.OPEN), true);
        g.fill(shape2);
        g.draw(shape2);


        //mouth
        g.setColor(Color.black);
        g.drawLine((int) (this.x+0.2*this.width), (int)(this.y+0.6*this.height), (int) (this.x+0.25*this.width), (int)(this.y+0.6*this.height));

        // Левая рука - повернута на 45 градусов вправо
        g.setColor(new Color(244, 222, 204));
        AffineTransform oldTransform = g.getTransform();
        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(45),
                (int)(this.x - 0.45 * this.width + 0.25 * this.width),
                (int)(this.y + 0.65 * this.height + 0.05 * this.height));
        g.setTransform(transform);
        g.fillOval(
                (int)(this.x - 0.45 * this.width),
                (int)(this.y + 0.65 * this.height),
                (int)(0.5 * this.width),
                (int)(0.1 * this.height)
        );
        g.setTransform(oldTransform);

// Контур левой руки
        g.setColor(Color.BLACK);
        oldTransform = g.getTransform();
        transform = new AffineTransform();
        transform.rotate(Math.toRadians(45),
                (int)(this.x - 0.45 * this.width + 0.25 * this.width),
                (int)(this.y + 0.65 * this.height + 0.05 * this.height));
        g.setTransform(transform);
        g.drawOval(
                (int)(this.x - 0.45 * this.width),
                (int)(this.y + 0.65 * this.height),
                (int)(0.5 * this.width),
                (int)(0.1 * this.height)
        );
        g.setTransform(oldTransform);

// Правая рука - повернута на 45 градусов влево
        g.setColor(new Color(244, 222, 204));
        oldTransform = g.getTransform();
        transform = new AffineTransform();
        transform.rotate(Math.toRadians(-45),
                (int)(this.x + 0.35 * this.width + 0.25 * this.width),
                (int)(this.y + 0.65 * this.height + 0.05 * this.height));
        g.setTransform(transform);
        g.fillOval(
                (int)(this.x + 0.35 * this.width),
                (int)(this.y + 0.65 * this.height),
                (int)(0.5 * this.width),
                (int)(0.1 * this.height)
        );
        g.setTransform(oldTransform);

// Контур правой руки
        g.setColor(Color.BLACK);
        oldTransform = g.getTransform();
        transform = new AffineTransform();
        transform.rotate(Math.toRadians(-45),
                (int)(this.x + 0.35 * this.width + 0.25 * this.width),
                (int)(this.y + 0.65 * this.height + 0.05 * this.height));
        g.setTransform(transform);
        g.drawOval(
                (int)(this.x + 0.35 * this.width),
                (int)(this.y + 0.65 * this.height),
                (int)(0.5 * this.width),
                (int)(0.1 * this.height)
        );
        g.setTransform(oldTransform);

// Рисуем ноги (овалы)
// Левая нога
        g.setColor(Color.BLACK);
        g.fillOval(
                (int)(this.x - 0.15 * this.width), // x-координата (слева от центра юбки)
                (int)(this.y + 0.8 * this.height + radiusY * 2), // начинается от нижней линии юбки
                (int)(0.2 * this.width), // ширина ноги
                (int)(0.3 * this.height) // высота ноги
        );

// Правая нога
        g.setColor(Color.BLACK);
        g.fillOval(
                (int)(this.x + 0.35 * this.width), // x-координата (справа от центра юбки)
                (int)(this.y + 0.8 * this.height + radiusY * 2), // начинается от нижней линии юбки
                (int)(0.2 * this.width), // ширина ноги
                (int)(0.3 * this.height) // высота ноги
        );

    }

}
