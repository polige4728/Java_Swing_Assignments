import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class BlockMovingByKeyFrame extends JFrame {
    public BlockMovingByKeyFrame() {
        super("스윙 바둑판 - 23011645 박종선");
        setSize(350, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JLabel("상하좌우 키로 블록 이동 / R: 초기화",
                SwingConstants.CENTER), BorderLayout.NORTH);

        MyPanel gridPanel = new MyPanel();
        add(gridPanel, BorderLayout.CENTER);
        add(gridPanel.getCountLabel(), BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
        SwingUtilities.invokeLater(gridPanel::requestFocusInWindow);
    }

    static class MyPanel extends JPanel {
        private static final int ROWS = 5;
        private static final int COLS = 5;
        private static final Color BLOCKCOLOR = Color.BLUE;
        private static final Color LINECOLOR = Color.PINK;
        private static final Color BASECOLOR = Color.WHITE;

        private JLabel[][] labels = new JLabel[ROWS][COLS];
        private JLabel countLabel = new JLabel("이동 횟수: 0", SwingConstants.CENTER);
        private int curRow = 2;
        private int curCol = 2;
        private int moveCount = 0;

        public MyPanel() {
            setLayout(new GridLayout(ROWS, COLS, 1, 1));
            setBackground(LINECOLOR);

            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    labels[i][j] = new JLabel();
                    labels[i][j].setOpaque(true);
                    labels[i][j].setBackground(BASECOLOR);
                    add(labels[i][j]);
                }
            }
            labels[curRow][curCol].setBackground(BLOCKCOLOR);

            setFocusable(true);
            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int nextRow = curRow;
                    int nextCol = curCol;

                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_LEFT:
                            nextCol--;
                            break;
                        case KeyEvent.VK_RIGHT:
                            nextCol++;
                            break;
                        case KeyEvent.VK_UP:
                            nextRow--;
                            break;
                        case KeyEvent.VK_DOWN:
                            nextRow++;
                            break;
                        case KeyEvent.VK_R:
                            resetBlock();
                            return;
                        default:
                            return;
                    }

                    if (nextRow < 0 || nextRow >= ROWS ||
                        nextCol < 0 || nextCol >= COLS) {
                        return;
                    }

                    labels[curRow][curCol].setBackground(BASECOLOR);
                    curRow = nextRow;
                    curCol = nextCol;
                    labels[curRow][curCol].setBackground(BLOCKCOLOR);
                    moveCount++;
                    updateCount();
                }
            });
        }

        public JLabel getCountLabel() {
            return countLabel;
        }

        private void updateCount() {
            countLabel.setText("이동 횟수: " + moveCount);
        }

        private void resetBlock() {
            labels[curRow][curCol].setBackground(BASECOLOR);
            curRow = 2;
            curCol = 2;
            labels[curRow][curCol].setBackground(BLOCKCOLOR);
            moveCount = 0;
            updateCount();
        }
    }

    public static void main(String[] args) {
        new BlockMovingByKeyFrame();
    }
}
