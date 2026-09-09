import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdvancedCalculator extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2, result;
    char operator;
    String history = "";
// #mahektheme used
    AdvancedCalculator() {
        setTitle("Advanced Calculator");
        setSize(320, 480);
        setLayout(null);
        getContentPane().setBackground(new Color(30,30,30));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display = new JTextField();
        display.setBounds(20, 30, 260, 50);
        display.setFont(new Font("Arial", Font.BOLD, 22));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display);

        String buttons[] = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+",
            "C","H"
        };

        int x = 20, y = 100;

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setBounds(x, y, 60, 50);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setFocusPainted(false);

            if ("+-*/=".contains(buttons[i])) {
                btn.setBackground(new Color(255,140,0));
                btn.setForeground(Color.WHITE);
            } 
            else if (buttons[i].equals("C")) {
                btn.setBackground(Color.RED);
                btn.setForeground(Color.WHITE);
            } 
            else if (buttons[i].equals("H")) {
                btn.setBackground(Color.BLUE);
                btn.setForeground(Color.WHITE);
            }
            else {
                btn.setBackground(new Color(60,60,60));
                btn.setForeground(Color.WHITE);
            }

            add(btn);
            btn.addActionListener(this);

            x += 70;
            if ((i + 1) % 4 == 0) {
                x = 20;
                y += 60;
            }
        }

        // 🔹 Keyboard Support
        addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();

                if ((c >= '0' && c <= '9') || c == '.') {
                    if (c == '.' && display.getText().contains(".")) return;
                    display.setText(display.getText() + c);
                }
                else if (c == '+' || c == '-' || c == '*' || c == '/') {
                    num1 = Double.parseDouble(display.getText());
                    operator = c;
                    display.setText("");
                }
                else if (c == '=' || c == '\n') {
                    calculate();
                }
            }
        });

        setFocusable(true);
        setVisible(true);
    }

    public void calculate() {
        num2 = Double.parseDouble(display.getText());

        switch(operator) {
            case '+':
                 result = num1 + num2;
                  break;
            case '-':
                 result = num1 - num2; 
            break;
            case '*':
                 result = num1 * num2;
                  break;
            case '/':
                 result = num1 / num2;
                  break;
        }

        // 🔹 History update
        history += num1 + " " + operator + " " + num2 + " = " + result + "\n";

        display.setText("" + result);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
            display.setText(display.getText() + cmd);
        } 
        else if (cmd.equals(".")) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }
        else if (cmd.equals("C")) {
            display.setText("");
        } 
        else if (cmd.equals("=")) {
            calculate();
        } 
        else if (cmd.equals("H")) {
            JOptionPane.showMessageDialog(this, history);
        }
        else {
            num1 = Double.parseDouble(display.getText());
            operator = cmd.charAt(0);
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new AdvancedCalculator();
    }
}

