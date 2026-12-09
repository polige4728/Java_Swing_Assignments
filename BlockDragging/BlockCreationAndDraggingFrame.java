package Assignment2;

import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockCreationAndDraggingFrame extends JFrame {
    public BlockCreationAndDraggingFrame() {
        super("블록 생성 및 드래깅 배치");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);
        setVisible(true);

        contentPane.setFocusable(true);
        contentPane.requestFocusInWindow();
    }

    class MyPanel extends JPanel {
        private MyMouse ml = new MyMouse();
        private JLabel selectedBlock = null;

        public MyPanel() {
            setLayout(null);

            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyChar() == 'm') {
                        createBlock();
                    }
                    else if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                        deleteBlock();
                    }
                    else if (e.getKeyChar() == '+' ||
                            e.getKeyCode() == KeyEvent.VK_ADD) {
                        resizeBlock(10);
                    }
                    else if (e.getKeyChar() == '-' ||
                            e.getKeyCode() == KeyEvent.VK_SUBTRACT) {
                        resizeBlock(-10);
                    }
                }
            });
        }

        private void createBlock() {
            JLabel la = new JLabel();

            la.setSize(80, 80);
            la.setLocation(100, 100);
            la.setOpaque(true);

            int r = (int)(Math.random() * 256);
            int g = (int)(Math.random() * 256);
            int b = (int)(Math.random() * 256);

            la.setBackground(new Color(r, g, b));

            la.addMouseListener(ml);
            la.addMouseMotionListener(ml);

            this.add(la);
            this.repaint();
        }

        private void selectBlock(JLabel la) {
            if (selectedBlock != null) {
                selectedBlock.setBorder(null);
            }

            selectedBlock = la;
            selectedBlock.setBorder(
                    BorderFactory.createLineBorder(Color.BLACK, 3)
            );

            requestFocusInWindow();
        }

        private void deleteBlock() {
            if (selectedBlock == null)
                return;

            this.remove(selectedBlock);
            selectedBlock = null;

            this.revalidate();
            this.repaint();
        }

        private void resizeBlock(int size) {
            if (selectedBlock == null)
                return;

            int width = selectedBlock.getWidth() + size;
            int height = selectedBlock.getHeight() + size;

            if (width < 30 || width > 200)
                return;

            selectedBlock.setSize(width, height);
            this.repaint();
        }

        class MyMouse extends MouseAdapter {
            private Point pressedP = null;

            @Override
            public void mousePressed(MouseEvent e) {
                JLabel la = (JLabel)e.getSource();

                selectBlock(la);
                pressedP = e.getPoint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point draggedP = e.getPoint();

                int distX = draggedP.x - pressedP.x;
                int distY = draggedP.y - pressedP.y;

                JLabel la = (JLabel)e.getSource();

                la.setLocation(
                        la.getX() + distX,
                        la.getY() + distY
                );
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
}
