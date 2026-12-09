package nw.report2;

import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.io.*;

// 描画キャンバス
public class PaintCanvas extends JPanel implements MouseListener,
        MouseMotionListener, ActionListener {
    Figure obj = null;
    double x, y;
    Paint4 p4;
    ArrayList<Figure> objList; // 描画する全オブジェクトを管理する
    ArrayList<Figure> redoList; // 元に戻すためのオブジェクトを管理する
    int mode = 0;

    PaintCanvas(Paint4 p, String fname) {
        this.p4 = p;
        objList = new ArrayList<Figure>();
        redoList = new ArrayList<Figure>();
        addMouseListener(this);
        addMouseMotionListener(this);
        if(fname != null) load(fname);
    }

    @Override public void mousePressed(MouseEvent e) {
        Point2D p = e.getPoint();

        x = p.getX();
        y = p.getY();
        if(p4.r1.isSelected()){ // 丸
            mode = 1;
            obj = new Dot();
        } else if(p4.r2.isSelected()){ // 円
            mode = 2;
            obj = new Circle();
        } else if(p4.r3.isSelected()){ // 四角
            mode = 2;
            obj = new Rect();
        } else if(p4.r4.isSelected()){ // 線
            mode = 2;
            obj = new Line();
        } else if(p4.r5.isSelected()){ // 楕円
            mode = 2;
            obj = new Ellipse();
        } else if(p4.r6.isSelected()){ // フラクタル
            mode = 2;
            // 描画開始時の深度を図形に保持する
            obj = new Fractal((Integer)p4.fractalDepth.getValue());
        }
        
        if(obj != null) {
            obj.moveto(x,y);

            if(p4.blackBtn.isSelected()){ // 黒
                obj.setColor(Color.BLACK);
            } else if(p4.redBtn.isSelected()){ // 赤
                obj.setColor(Color.RED);
            } else if(p4.blueBtn.isSelected()){ // 青
                obj.setColor(Color.BLUE);
            } else if(p4.greenBtn.isSelected()){ // 緑
                obj.setColor(Color.GREEN);
            }
        }
        repaint();
    }

    @Override public void mouseDragged(MouseEvent e) {
        Point2D p = e.getPoint();

        x = p.getX();
        y = p.getY();
        if(mode == 1){
            obj.moveto(x, y);
        } else if(mode == 2){
            obj.setWH(x - obj.x, y - obj.y); // 幅と高さの設定
        }
        repaint();
    }

    @Override public void mouseReleased(MouseEvent e) {
        Point2D p = e.getPoint();

        x = p.getX();
        y = p.getY();
        if(mode == 1) obj.moveto(x, y);
        else if(mode == 2) obj.setWH(x - obj.x, y - obj.y);
        // 移動を伴わないフラクタルのクリックは履歴に追加しない
        boolean fractalClick = obj instanceof Fractal && obj.w == 0 && obj.h == 0;
        if(mode >= 1 && !fractalClick){
            objList.add(obj);
            redoList.clear(); // redoList をクリア
        }
        obj = null;
        mode = 0;
        repaint();
    }

    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}

    @Override public void actionPerformed(ActionEvent e){ //ボタン
        if(e.getSource() == p4.endBtn) { // 終了ボタン
            save("paint.dat");
            System.exit(0);
        } else if(e.getSource() == p4.clearBtn){ // クリアボタン
            objList.clear();
            redoList.clear();
            repaint();
        } else if(e.getSource() == p4.undoBtn) { // 元に戻すボタン
            if(objList.size() <= 0) return;
            redoList.add(objList.remove(objList.size() - 1));
            repaint();
        } else if(e.getSource() == p4.redoBtn) { // やり直しボタン
            if(redoList.size() <= 0) return;
            objList.add(redoList.remove(redoList.size() - 1));
            repaint();
        }
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        Figure f;
        for(int i = 0; i < objList.size(); i++){//objList のすべての要素について
            f = objList.get(i); // i 番目の要素取得．
            f.paint(g2); // その要素の paint メソッド呼出し
        }
        if(obj != null && mode > 1) obj.paint(g2); // 現在作成中の要素も描画
    }

    public void save(String fname){
        try {
            FileOutputStream fos = new FileOutputStream(fname);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(objList);
            oos.close();
            fos.close();
        } catch(IOException e){ e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void load(String fname){
        try {
            FileInputStream fis = new FileInputStream(fname);
            ObjectInputStream ois = new ObjectInputStream(fis);
            objList = (ArrayList<Figure>)ois.readObject();
            redoList.clear(); // redoList をクリア
            ois.close();
            fis.close();
        } catch(IOException e){ e.printStackTrace();
        } catch(ClassNotFoundException e){ e.printStackTrace();
        }
        repaint(); // 再描画
    }
}
