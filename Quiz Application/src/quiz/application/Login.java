package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Login extends JFrame implements ActionListener{    //Inheritence is used   and ActionListener for click event of buttons.
    
    JButton rules, back;  
    JTextField tfname;
    
Login() {
    getContentPane().setBackground(Color.WHITE);
    setLayout(null);
    ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/demonquiz_11zon.jpeg"));
    JLabel image = new JLabel(i1);
    image.setBounds(0, 0, 580, 450);
    add(image);
    
    JLabel heading = new JLabel ("Demon Slayer Quiz");
    heading.setBounds(590,30,330,85);//(left_breadth, upside, length, width)
    heading.setFont(new Font("Times New Roman", Font.BOLD, 38));
    heading.setForeground(Color.red);
    add (heading);
    
    JLabel name = new JLabel ("Enter Your Name");
    name.setBounds(635,115,300,55);
    name.setFont(new Font("Times New Roman", Font.BOLD, 30));
    name.setForeground(new Color(30,144,255));//(left_breadth, upside, length, width)
    add (name);
    
    
    tfname = new JTextField();
    tfname.setBounds(600,200,310,25);//(left_breadth, upside, length, width)
    tfname.setFont(new Font("Times New Roman", Font.BOLD, 22));
    add(tfname);
    
    rules= new JButton("Rules");
    rules.setBounds(600,290,120,25);
    rules.setBackground(new Color(30,144,254));
    rules.setForeground(Color.WHITE);
    rules.addActionListener(this);
    add(rules);
    
    back = new JButton("Back");
    back.setBounds(800,290,120,25);
    back.setBackground(new Color(30,144,254));
    back.setForeground(Color.WHITE);
    back.addActionListener(this);
    add(back);
    
    
    setSize(1000,500);
    setLocation(200,140);
    setVisible(true);
    
}

public void actionPerformed(ActionEvent ae){
    if (ae.getSource()== rules) {
        String name =  tfname.getText();
        setVisible(false);
        new Rules(name);
    }else if(ae.getSource()== back) {
        setVisible(false);
    }
}

 public static void main(String[] args){
 new Login();
        
    }
    
}


