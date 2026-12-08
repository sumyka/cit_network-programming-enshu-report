package nw.report2;

import java.awt.*;
import java.awt.geom.*;
public class Rect extends Figure{
    Rectangle2D f;
    double dx, dy;

    @Override public void paint(Graphics2D g){ // 描画のための処理
        dx = Math.abs(w);
        dy = Math.abs(h);
        f = new Rectangle2D.Double(
            x - dx, y - dy, 
            dx * 2, dy * 2
        );
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f); //g.fill(f);
    }
}
