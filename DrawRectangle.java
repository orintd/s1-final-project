import java.awt.*;

import javax.swing.*;


public class DrawRectangle extends JPanel{
    private int borderWidth = 13;
    int borderHeight = 13;
    int bufferTop = 196;
    private int row, col, y, x;
    
    public DrawRectangle(int a){
        this.row = a % 4;
        this.col = (a-1) / 4;
        if (row != 0)
            this.y = (row-1) * (157 + borderHeight) + bufferTop;
        else
            this.y = 3 * (157 + borderHeight) + bufferTop;
        // past here is incorrect
            this.x = col * (282 + borderWidth) + borderWidth;
    }

     public void draw (Graphics g) {
		
        g.setColor(Color.black);
        g.fillRect(this.x, this.y, 283, 158);
    }
}

 