package nw.report2;

import java.awt.*;
import java.awt.geom.*;

public class Fractal extends Figure {
    private static final long serialVersionUID = 1L;
    static final int DEFAULT_DEPTH = 4;
    static final int MAX_DEPTH = 6;
    private static final double MIN_SIZE = 16.0;

    private final int depth;

    Fractal(int depth){
        this.depth = Math.max(0, Math.min(depth, MAX_DEPTH));
    }

    @Override public void paint(Graphics2D g){
        if(w == 0 && h == 0) return;

        // 始点と終点の中点を基準に外接矩形を求める。水平・垂直のドラッグでも高さと幅を確保する
        double width = Math.max(Math.abs(w), MIN_SIZE);
        double height = Math.max(Math.abs(h), MIN_SIZE);
        double left = x + (w - width) / 2;
        double top = y + (h - height) / 2;

        // 上辺の中央と下辺の両端を三角形の頂点にする
        Path2D.Double triangles = new Path2D.Double();
        addTriangles(triangles, left + width / 2, top, left, top + height,
                left + width, top + height, depth);
        g.setPaint(color);
        g.fill(triangles);
    }

    private void addTriangles(Path2D.Double triangles, double ax, double ay,
                              double bx, double by, double cx, double cy, int remainingDepth){
        // 深度が0になったら、この三角形を描画用のパスに追加して再帰を終了する
        if(remainingDepth == 0){
            triangles.moveTo(ax, ay);
            triangles.lineTo(bx, by);
            triangles.lineTo(cx, cy);
            triangles.closePath();
            return;
        }

        // 3辺の中点を求め、中央を空けて頂点側の小三角形だけを再帰的に分割する
        double abx = (ax + bx) / 2;
        double aby = (ay + by) / 2;
        double bcx = (bx + cx) / 2;
        double bcy = (by + cy) / 2;
        double cax = (cx + ax) / 2;
        double cay = (cy + ay) / 2;
        addTriangles(triangles, ax, ay, abx, aby, cax, cay, remainingDepth - 1);
        addTriangles(triangles, abx, aby, bx, by, bcx, bcy, remainingDepth - 1);
        addTriangles(triangles, cax, cay, bcx, bcy, cx, cy, remainingDepth - 1);
    }
}
