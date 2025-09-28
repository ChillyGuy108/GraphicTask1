import java.awt.*;
import javax.swing.Timer;

public class Projector {
    private int windowWidth;
    private Color[] circleColors;
    private int currentColorIndex = 0;


    private static final Color[] COLOR_SEQUENCE = {
            Color.RED, Color.YELLOW, Color.BLUE,
            Color.GREEN, Color.ORANGE, Color.MAGENTA
    };

    public Projector(int windowWidth) {
        this.windowWidth = windowWidth;
        this.circleColors = new Color[]{Color.RED, Color.YELLOW, Color.BLUE};
    }


    public void updateAnimation() {
        currentColorIndex = (currentColorIndex + 1) % COLOR_SEQUENCE.length;


        for (int i = 0; i < circleColors.length; i++) {
            int colorIndex = (currentColorIndex + i) % COLOR_SEQUENCE.length;
            circleColors[i] = COLOR_SEQUENCE[colorIndex];
        }
    }


    public void setCircleColors(Color[] colors) {
        if (colors.length >= 3) {
            this.circleColors = colors;
        }
    }

    void draw(Graphics gr) {
        int baseWidth = 200;
        int baseHeight = 100;
        int lampWidth = 50;
        int lampHeight = 100;
        int circleSize = 40;
        int rightMargin = 20;
        int topMargin = 20;


        int projectorRight = this.windowWidth - rightMargin;
        int projectorLeft = projectorRight - baseWidth;
        int projectorTop = topMargin;
        int projectorBottom = projectorTop + baseHeight;


        int lampLeft = projectorLeft + (baseWidth - lampWidth) / 2;
        int lampRight = lampLeft + lampWidth;
        int lampTop = projectorTop - lampHeight;


        gr.drawLine(projectorLeft, projectorTop, projectorLeft, projectorBottom);
        gr.drawLine(projectorLeft, projectorBottom, projectorRight, projectorBottom);
        gr.drawLine(projectorRight, projectorTop, projectorRight, projectorBottom);
        gr.drawLine(projectorLeft, projectorTop, projectorRight, projectorTop);

        gr.drawLine(lampLeft, lampTop, lampLeft, projectorTop);
        gr.drawLine(lampRight, lampTop, lampRight, projectorTop);
        gr.drawLine(lampLeft, lampTop, lampRight, lampTop);
        gr.drawLine(lampLeft, projectorTop, lampRight, projectorTop);


        gr.setColor(Color.DARK_GRAY);
        gr.fillPolygon(
                new int[]{projectorLeft, projectorLeft, projectorRight, projectorRight},
                new int[]{projectorTop, projectorBottom, projectorBottom, projectorTop},
                4
        );


        int circleTop = projectorTop + (baseHeight - circleSize) / 2;
        int circleSpacing = (baseWidth - 3 * circleSize) / 4;

        gr.setColor(Color.black);
        gr.drawOval(projectorLeft + circleSpacing, circleTop, circleSize, circleSize);
        gr.setColor(Color.RED);
        gr.fillOval(projectorLeft + circleSpacing, circleTop, circleSize, circleSize);


        gr.setColor(Color.black);
        gr.drawOval(projectorLeft + circleSpacing * 2 + circleSize, circleTop, circleSize, circleSize);
        gr.setColor(Color.YELLOW);
        gr.fillOval(projectorLeft + circleSpacing * 2 + circleSize, circleTop, circleSize, circleSize);


        gr.setColor(Color.black);
        gr.drawOval(projectorLeft + circleSpacing * 3 + circleSize * 2, circleTop, circleSize, circleSize);
        gr.setColor(Color.BLUE);
        gr.fillOval(projectorLeft + circleSpacing * 3 + circleSize * 2, circleTop, circleSize, circleSize);

        gr.setColor(Color.DARK_GRAY);
        gr.fillPolygon(
                new int[]{lampLeft, lampLeft, lampRight, lampRight},
                new int[]{lampTop, projectorTop, projectorTop, lampTop},
                4
        );

        // Первый кружок
        gr.setColor(Color.black);
        gr.drawOval(projectorLeft + circleSpacing, circleTop, circleSize, circleSize);
        gr.setColor(circleColors[0]);
        gr.fillOval(projectorLeft + circleSpacing, circleTop, circleSize, circleSize);

        // Второй кружок
        gr.setColor(Color.black);
        gr.drawOval(projectorLeft + circleSpacing * 2 + circleSize, circleTop, circleSize, circleSize);
        gr.setColor(circleColors[1]);
        gr.fillOval(projectorLeft + circleSpacing * 2 + circleSize, circleTop, circleSize, circleSize);

        // Третий кружок
        gr.setColor(Color.black);
        gr.drawOval(projectorLeft + circleSpacing * 3 + circleSize * 2, circleTop, circleSize, circleSize);
        gr.setColor(circleColors[2]);
        gr.fillOval(projectorLeft + circleSpacing * 3 + circleSize * 2, circleTop, circleSize, circleSize);


    }
}