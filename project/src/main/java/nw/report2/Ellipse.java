package nw.report2;

import java.awt.*;
import java.awt.geom.*;
public class Ellipse extends Figure{
    Ellipse2D f;
    double rx, ry;

    @Override public void paint(Graphics2D g){ // 描画のための処理
        rx = Math.abs(w) * Math.sqrt(2);
        ry = Math.abs(h) * Math.sqrt(2);
        f = new Ellipse2D.Double(
            x - rx, y - ry, 
            rx * 2, ry * 2
        );
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f); //g.fill(f);
    }
}
