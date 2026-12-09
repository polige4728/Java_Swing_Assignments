package Assignment1;


import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class Plate4x4Frame extends JFrame {
    private Color[] color = {
        Color.RED, Color.YELLOW, Color.ORANGE, Color.GREEN,
        Color.CYAN, Color.BLUE, Color.MAGENTA, Color.GRAY,
        Color.PINK, Color.LIGHT_GRAY, Color.WHITE, Color.DARK_GRAY,
        Color.BLACK
    };

    private String[] colorName = {
        "RED", "YELLOW", "ORANGE", "GREEN",
        "CYAN", "BLUE", "MAGENTA", "GRAY",
        "PINK", "LIGHT_GRAY", "WHITE", "DARK_GRAY",
        "BLACK"
    };

    private JLabel[] label = new JLabel[16];
    private Random random = new Random();

    public Plate4x4Frame() {
        super("4x4 Color 프레임 - 23011645 박종선");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container c = getContentPane();
        c.setLayout(new BorderLayout());

        JPanel board = new JPanel(new GridLayout(4, 4));

        for (int i = 0; i < label.length; i++) {
            label[i] = new JLabel("" + i, SwingConstants.CENTER);
            label[i].setOpaque(true);
            label[i].setBackground(color[i % color.length]);

            board.add(label[i]);
        }

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2));

        JButton randomButton = new JButton("랜덤");
        JButton changeButton = new JButton("색상 변경");

        randomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                randomColor();
            }
        });

        changeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeColor();
            }
        });

        buttonPanel.add(randomButton);
        buttonPanel.add(changeButton);

        c.add(board, BorderLayout.CENTER);
        c.add(buttonPanel, BorderLayout.SOUTH);

        setSize(500, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void randomColor() {
        Color[] shuffled = new Color[label.length];

        for (int i = 0; i < shuffled.length; i++) {
            shuffled[i] = color[i % color.length];
        }

        for (int i = shuffled.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Color tmp = shuffled[i];
            shuffled[i] = shuffled[j];
            shuffled[j] = tmp;
        }

        for (int i = 0; i < label.length; i++) {
            label[i].setBackground(shuffled[i]);
        }
    }

    private void changeColor() {
        String num = JOptionPane.showInputDialog(
            this, "변경할 칸 번호 (0~15): "
        );

        if (num == null)
            return;

        int index;

        try {
            index = Integer.parseInt(num.trim());
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "올바른 숫자를 입력하세요."
            );
            return;
        }

        if (index < 0 || index >= label.length) {
            JOptionPane.showMessageDialog(
                this, "번호 입력 (0~15): "
            );
            return;
        }

        JDialog dialog = new JDialog(this, "색상 선택", true);
        dialog.setLayout(new GridLayout(4, 4, 5, 5));

        for (int i = 0; i < color.length; i++) {
            final Color selectedColor = color[i];

            JButton button = new JButton(colorName[i]);
            button.setBackground(selectedColor);
            button.setOpaque(true);

            if (selectedColor.equals(Color.BLACK) ||
                selectedColor.equals(Color.BLUE) ||
                selectedColor.equals(Color.DARK_GRAY)) {
                button.setForeground(Color.WHITE);
            }

            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    label[index].setBackground(selectedColor);
                    dialog.dispose();
                }
            });

            dialog.add(button);
        }

        dialog.setSize(500, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
    	new Plate4x4Frame();
    }
}

