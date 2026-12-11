import java.awt.*;

import javax.swing.*;


public class DrawRectangle extends JPanel{
    int borderWidth = 13;
    int borderHeight = 13;
    int bufferTop = 196;
    int row, col, y, x;
    
    public DrawRectangle(int a){
        this.row = a % 4;
        this.col = a / 4;
        if (row != 0)
            this.y = (row-1) * (157 + borderHeight) + bufferTop;
        else
            this.y = 3 * (157 + borderHeight) + bufferTop;
        // past here is incorrect
        if (col != 0)
            this.x = (col-1) * (282 + borderWidth) + borderWidth;
        else
            this.x = 3 * (282 + borderWidth) + borderWidth;
    }

     public void draw (Graphics g) {
		
        g.setColor(Color.black);
        g.fillRect(this.x, this.y, 283, 158);
    }
}

 