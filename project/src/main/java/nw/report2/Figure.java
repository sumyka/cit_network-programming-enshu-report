package nw.report2;

import java.awt.*;

public class Figure extends Coord {
    Color color;
    double w, h;
    Figure(){
        color = Color.BLACK;
    }

    public void paint(Graphics2D g){} // 描画処理用（ただしここでは描画しない）

    public void setWH(double w, double h){
        this.w = w;
        this.h = h;
    }

    public void setColor(Color c){
        color = c;
    }
}
