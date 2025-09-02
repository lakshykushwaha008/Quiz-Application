package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener{

    String name;
    JButton start, back;
    
    Rules(String name) {
        this.name = name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel ("Welcome " +   name  + " to Demon Slayer Quiz");
        heading.setBounds(50,20,700,30);//(left_breadth, upside, length, width)
        heading.setFont(new Font("Times New Roman", Font.BOLD, 28));
        heading.setForeground(new Color(30, 144, 254));
        add (heading);
        
        JLabel rules = new JLabel();
        rules.setBounds(20,90,700,350);//(left_breadth, upside, length, width)
        rules.setFont(new Font("Tahoma", Font.PLAIN, 18));
        rules.setText(
                      "<html>"+
                "1. You must answer all questions within the given time limit." + "<br><br>" +
                "2. Read each question carefully before answering." + "<br><br>" +
                "3. Only one answer per question is allowed." + "<br><br>" +
                "4. Once submitted, an answer cannot be changed." + "<br><br>" +
                "5. Read each question carefully before answering." + "<br><br>" +
                "6. Keep your focus on the quiz and avoid distractions." + "<br><br>" +
                "7. Any form of cheating or unfair play will lead to disqualification." + "<br><br>" +
                "8. Points will only be awarded for clear and correct answers." + "<br><br>" +
                      "<html>"
         
        );

        add(rules);
    
    back = new JButton("Back");
    back.setBounds(250,500,100,30);
    back.setBackground(new Color(30,144,254));
    back.setForeground(Color.WHITE);
    back.addActionListener(this);
    add(back);
    
    start = new JButton("Start");
    start.setBounds(400,500,100,30);
    start.setBackground(new Color(30,144,254));
    start.setForeground(Color.WHITE);
    start.addActionListener(this);
    add(start);
    
        
        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);
    } 
     public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new Login();
        }
    }
    
    public static void main(String[] args) {
        new Rules("User");
    }
}

