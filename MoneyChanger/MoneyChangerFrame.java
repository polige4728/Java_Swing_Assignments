package MoneyChangerFrame;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("Money Changer - 23011645 박종선");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());
        setSize(360, 310);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int[] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1};
        private String[] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"};
        private JTextField source;
        private JTextField[] tf = new JTextField[8];

        public MyPanel() {
            setBackground(Color.ORANGE);
            setLayout(null);

            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setBounds(15, 20, 50, 20);
            add(la);

            source = new JTextField(30);
            source.setBounds(75, 20, 105, 20);
            add(source);

            JButton calcBtn = new JButton("계산");
            calcBtn.setBounds(185, 20, 70, 20);
            add(calcBtn);

            JButton resetBtn = new JButton("초기화");
            resetBtn.setBounds(260, 20, 80, 20);
            add(resetBtn);

            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setBounds(50, 55 + i * 24, 65, 20);
                add(la);

                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setBounds(125, 55 + i * 24, 80, 20);
                tf[i].setEditable(false);
                add(tf[i]);
            }

            calcBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    calculateMoney();
                }
            });

            resetBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    resetFields();
                }
            });
        }

        private void calculateMoney() {
            String str = source.getText().trim();
            if (str.length() == 0) {
                JOptionPane.showMessageDialog(this, "금액을 입력하세요.");
                return;
            }

            int money;
            try {
                money = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "0 이상의 정수를 입력하세요.");
                return;
            }

            if (money < 0) {
                JOptionPane.showMessageDialog(this, "0 이상의 정수를 입력하세요.");
                return;
            }

            for (int i = 0; i < unit.length; i++) {
                int res = money / unit[i];
                tf[i].setText(Integer.toString(res));
                money = money % unit[i];
            }
        }

        private void resetFields() {
            source.setText("");
            for (int i = 0; i < tf.length; i++) {
                tf[i].setText("");
            }
            source.requestFocusInWindow();
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}
