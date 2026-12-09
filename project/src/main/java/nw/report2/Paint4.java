package nw.report2;

import javax.swing.*;
import java.awt.*;

public class Paint4 extends JFrame {
    JButton clearBtn;
    JButton endBtn;
    JButton undoBtn;
    JButton redoBtn;
    ButtonGroup bg;
    JRadioButton r1, r2, r3, r4, r5, r6;
    JSpinner fractalDepth;

    ButtonGroup colorBg;
    JRadioButton blackBtn, redBtn, blueBtn, greenBtn;

    public static void main(String[] args) {
        Paint4 p = new Paint4();
        PaintCanvas canvas;
        String fname = null;

        if(args.length == 1) fname = args[0];
        p.setTitle("Paint4");
        // canvas
        canvas = new PaintCanvas(p, fname);
        canvas.setBackground(Color.WHITE);

        JToolBar toolBar = new JToolBar(JToolBar.VERTICAL);
        toolBar.setFloatable(false);

        p.r1 = new JRadioButton("丸",true);
        p.r2 = new JRadioButton("円");
        p.r3 = new JRadioButton("四角");
        p.r4 = new JRadioButton("線");
        p.r5 = new JRadioButton("楕円");
        p.r6 = new JRadioButton("フラクタル");
        p.bg = new ButtonGroup();
        p.bg.add(p.r1);
        p.bg.add(p.r2);
        p.bg.add(p.r3);
        p.bg.add(p.r4);
        p.bg.add(p.r5);
        p.bg.add(p.r6);
        p.fractalDepth = new JSpinner(new SpinnerNumberModel(
                Fractal.DEFAULT_DEPTH, 0, Fractal.MAX_DEPTH, 1));
        p.fractalDepth.setMaximumSize(new Dimension(Short.MAX_VALUE,
                p.fractalDepth.getPreferredSize().height));
        JLabel depthLabel = new JLabel("再帰深度");
        depthLabel.setLabelFor(p.fractalDepth);
        p.blackBtn = new JRadioButton("黒",true);
        p.redBtn = new JRadioButton("赤");
        p.blueBtn = new JRadioButton("青");
        p.greenBtn = new JRadioButton("緑");

        p.colorBg = new ButtonGroup();
        p.colorBg.add(p.blackBtn);
        p.colorBg.add(p.redBtn);
        p.colorBg.add(p.blueBtn);
        p.colorBg.add(p.greenBtn);

        p.clearBtn = new JButton("消去");
        p.endBtn = new JButton("終了");
        p.undoBtn = new JButton("元に戻す");
        p.redoBtn = new JButton("やり直し");

        p.clearBtn.addActionListener(canvas);
        p.endBtn.addActionListener(canvas);
        p.undoBtn .addActionListener(canvas);
        p.redoBtn .addActionListener(canvas);

        toolBar.add(p.r1);
        toolBar.add(p.r2);
        toolBar.add(p.r3);
        toolBar.add(p.r4);
        toolBar.add(p.r5);
        toolBar.add(p.r6);
        toolBar.add(depthLabel);
        toolBar.add(p.fractalDepth);

        toolBar.addSeparator(new Dimension(0,20));
        toolBar.add(p.clearBtn);
        toolBar.add(p.endBtn);
        toolBar.add(p.undoBtn);
        toolBar.add(p.redoBtn);

        toolBar.addSeparator(new Dimension(0, 20));
        toolBar.add(p.blackBtn);
        toolBar.add(p.redBtn);
        toolBar.add(p.blueBtn);
        toolBar.add(p.greenBtn);

        p.getContentPane().add(toolBar, BorderLayout.EAST);
        p.getContentPane().add(canvas, BorderLayout.CENTER);
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setSize(900, 600);
        p.setLocationRelativeTo(null);
        p.setVisible(true);
    }
}
