import java.awt.*;

public class DJ {
    private int windowWidth;
    private int  windowHeight;
    public DJ(int windowWidth, int windowHeight){
        this.windowWidth=windowWidth;
        this.windowHeight=windowHeight;
    }
    void draw(Graphics gr){
        //bar
        gr.drawLine((int) (windowWidth/2.5), (int) ((0.6) * windowHeight), (int) (windowWidth/2.5), (int) (0.4*windowHeight));
        gr.drawLine((int) (windowWidth/2.5), (int) (0.4*windowHeight), (int) (windowWidth/1.4), (int) (0.4*windowHeight) );
        gr.drawLine((int) (windowWidth/1.4), (int) (0.4*windowHeight), (int) (windowWidth/1.4), (int) (0.6 * windowHeight));
        gr.drawLine((int) (windowWidth/2.5), (int) ((0.6) * windowHeight),(int) (windowWidth/1.4), (int) (0.6 * windowHeight));
        gr.setColor(new Color(165, 42, 42));
        gr.fillPolygon(
                new int[]{ (int) (windowWidth/1.4), (int) (windowWidth/1.4), (int) (windowWidth/2.5), (int) (windowWidth/2.5)},
                new int[]{ (int) (0.4*windowHeight),(int) ((0.6) * windowHeight),(int) ((0.6) * windowHeight),  (int) (0.4*windowHeight)},
                4
        );
        //DJ's head
        int rectWidth=(int) (windowWidth/1.4)-(int) (windowWidth/2.5);
        int circleDiameter = rectWidth / 2;
        int circleRadius = circleDiameter / 2;
        int circleCenterX= (int) (windowWidth/2.5) + rectWidth/2;
        int circleCenterY=(int) (0.4 * windowHeight)-circleRadius;
        gr.drawOval(circleCenterX - circleRadius, circleCenterY - circleRadius,
                circleDiameter, circleDiameter);
        gr.setColor(new Color(244, 222, 204));
        gr.fillOval(circleCenterX - circleRadius, circleCenterY - circleRadius,
                circleDiameter, circleDiameter);

        //earphones
        gr.setColor(Color.BLACK);
        gr.drawOval((int) (circleCenterX - circleRadius*1.4), circleCenterY - circleRadius/3,
                circleDiameter/5, circleDiameter/3);
        gr.fillOval((int) (circleCenterX - circleRadius*1.4), circleCenterY - circleRadius/3,
                circleDiameter/5, circleDiameter/3);
        gr.drawOval((int) ((int) (circleCenterX - circleRadius*1.4)+circleDiameter*1.2), circleCenterY - circleRadius/3,
                circleDiameter/5, circleDiameter/3);
        gr.fillOval((int) ((int) (circleCenterX - circleRadius*1.4)+circleDiameter*1.2), circleCenterY - circleRadius/3,
                circleDiameter/5, circleDiameter/3);
        int leftCupX = (int) (circleCenterX - circleRadius * 1.4);
        int rightCupX = (int) (leftCupX + circleDiameter * 1.2);
        int cupsY = circleCenterY - circleRadius / 3;
        int cupWidth = circleDiameter / 5;
        int cupHeight = circleDiameter / 3;
        int leftConnectionX = leftCupX + (cupWidth / 2);
        int rightConnectionX = rightCupX + (cupWidth / 2);
        int connectionY = cupsY;
        int arcWidth = rightConnectionX - leftConnectionX;
        int arcHeight = arcWidth / 3;
        int arcX = leftConnectionX;
        int arcY = connectionY - arcHeight;
        gr.drawArc(arcX, arcY, arcWidth,  (arcHeight * 3), 0, 180);
      //glasses
        int glassesWidth = (int) (circleDiameter * 0.8);
        int glassesHeight = (int) (circleDiameter * 0.25);
        int bridgeWidth = (int) (circleDiameter * 0.1);
        int leftLensX = circleCenterX - circleRadius - glassesWidth / 4;
        int leftLensY = circleCenterY - circleRadius / 3;
        int rightLensX = circleCenterX + circleRadius - glassesWidth * 3 / 4;
        int rightLensY = leftLensY;
        gr.setColor(Color.BLACK);
        gr.drawArc(leftLensX, leftLensY, glassesWidth, glassesHeight, 0, -180);
        gr.drawArc(rightLensX, rightLensY, glassesWidth, glassesHeight, 0, -180);
        gr.drawLine(leftLensX + glassesWidth, leftLensY + glassesHeight / 2,
                rightLensX, rightLensY + glassesHeight / 2);
        gr.setColor(Color.BLACK);
        gr.fillArc(leftLensX, leftLensY, glassesWidth, glassesHeight, 0, -180);
        gr.fillArc(rightLensX, rightLensY, glassesWidth, glassesHeight, 0, -180);
        //smile
        int smileWidth = (int) (circleDiameter * 0.5);
        int smileHeight = (int) (circleDiameter * 0.2);
        int smileX = circleCenterX - smileWidth / 2;
        int smileY = circleCenterY + circleRadius / 3;
        gr.setColor(Color.BLACK);
        gr.drawArc(smileX, smileY, smileWidth, smileHeight, 0, -180);
        //bar sign
        gr.setColor(Color.GRAY); // Серый цвет
        int barWidth = (int) (windowWidth/1.4) - (int) (windowWidth/2.5);
        int barHeight = (int) (0.6 * windowHeight) - (int) (0.4 * windowHeight);
        int fontSize = (int) (barHeight * 2.0 / 3.0);
        Font djFont = new Font("Arial", Font.BOLD, fontSize);
        gr.setFont(djFont);
        FontMetrics fm = gr.getFontMetrics();
        int textWidth = fm.stringWidth("DJ");
        int textHeight = fm.getHeight();
        int x = (int) (windowWidth/2.5) + (rectWidth - textWidth) / 2;
        int y = (int) (0.4 * windowHeight) + (barHeight - textHeight) / 2 + fm.getAscent();
        gr.drawString("DJ", x, y);




    }
}
