import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;
//impoort java.swing.border.LineBorder;

public class Calculator {
    
    int boardWidth = 360;
    int boardHeight = 540;

    Color lgrey = new Color(212, 212, 210);
    Color dgrey = new Color(80, 80, 80);
    Color cblack = new Color(28, 28, 28);
    Color corange = new Color(255, 149, 0);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String a = "0";
    String operator = null;
    String b = null;

    Calculator() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);//centers window
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(cblack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Ariel", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(cblack);
        frame.add(buttonsPanel);

        for (int i = 0; i < buttonValues.length; i++) {

            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Ariel", Font.PLAIN,30));
            button.setText(buttonValue);
            button.setFocusable(false);//removes box around button when pressed

            button.setBorder(new LineBorder(cblack));
            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(lgrey);
                button.setForeground(cblack);
            } else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(corange);
                button.setForeground(Color.white);
            } else {
                button.setBackground(dgrey);
                button.setForeground(Color.white);
            }

            buttonsPanel.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if (buttonValue == "=") {

                            if (a != null) {
                                b = displayLabel.getText();
                                double numA = Double.parseDouble(a);
                                double numB = Double.parseDouble(b);

                                switch (operator) {
                                    case "+":
                                        displayLabel.setText(flipCheck(numA + numB));
                                        break;
                                    case "-":
                                        displayLabel.setText(flipCheck(numA - numB));
                                        break;
                                    case "×":
                                        displayLabel.setText(flipCheck(numA * numB));
                                        break;
                                    default:
                                        displayLabel.setText(flipCheck(numA / numB));
                                        break;
                                }

                                clearAll();
                            }
                        } 
                        else {
                            if (operator == null) {
                                a = displayLabel.getText();
                                displayLabel.setText("0");
                                b = "0";
                            }
                            operator = buttonValue;
                        }
                    } 
                    
                    else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                        if (buttonValue == "AC") {
                            clearAll();
                            displayLabel.setText("0");
                        } 
                        else if (buttonValue == "+/-") {
                            double flippedValue = Double.parseDouble(displayLabel.getText()) * -1;
                            displayLabel.setText(flipCheck(flippedValue));
                        }
                        else {
                            displayLabel.setText(Double.toString(Double.parseDouble(displayLabel.getText()) / 100));
                        }
                    } 
                    
                    else {
                        if (buttonValue == ".") {
                            if (!displayLabel.getText().contains(buttonValue)) {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        } else if ("0123456789".contains(buttonValue)) {
                            if (displayLabel.getText().equals("0")) {
                                displayLabel.setText(buttonValue);
                            } else {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        } else {
                            displayLabel.setText(flipCheck(Math.sqrt(Double.parseDouble(displayLabel.getText()))));
                        }
                    }
                }
            });
        }
    }

    void clearAll() {
        a = "0";
        operator = null;
        b = null;
    }

    String flipCheck(double d) {
        if (d % 1 == 0) {
            return Integer.toString((int) d);
        }
        else {
            return Double.toString(d);
        }
    }
    
}
