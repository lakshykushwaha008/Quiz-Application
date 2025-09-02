package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;

public class Quiz extends JFrame implements ActionListener {
    
    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];
    JLabel qno, question;
    ButtonGroup groupoptions;
    JRadioButton opt1, opt2, opt3, opt4;
    JButton next, submit, lifeline;
    
    public static int timer = 15;
    public static int ans_given = 0;
    public static int count = 0;
    public static int score = 0;
    
    String name;
    
    Quiz(String name) {
        this.name = name;
        score = 0; // reset score at start
        for (int i = 0; i < useranswers.length; i++) {
            useranswers[i][0] = ""; // initialize all answers
        }

        setBounds(50,0,1300,650);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/quiz.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1300, 300);
        add(image);
        
        qno = new JLabel();
        qno.setBounds(100,340,50,30);
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(qno);
        
        question = new JLabel();
        question.setBounds(150,340,900,30);
        question.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(question);
        
        // QUESTIONS
        questions[0][0] = "Which type of sword do demon slayers primarily use?";
        questions[0][1] = "Tsurugi";
        questions[0][2] = "Wakizashi";
        questions[0][3] = "Zanpakuto";
        questions[0][4] = "Nichirin";

        questions[1][0] = "What is Tanjiro's greatest sense?";
        questions[1][1] = "Sight";
        questions[1][2] = "Taste";
        questions[1][3] = "Smell";
        questions[1][4] = "Hearing";

        questions[2][0] = "How many Kizuki's were there under Kibutsuji Muzan?";
        questions[2][1] = "8";
        questions[2][2] = "10";
        questions[2][3] = "12";
        questions[2][4] = "14";

        questions[3][0] = "How many Hashira's are there?";
        questions[3][1] = "9";
        questions[3][2] = "7";
        questions[3][3] = "8";
        questions[3][4] = "10";

        questions[4][0] = "Why does Zenitsu have yellow hair?";
        questions[4][1] = "His master made it yellow";
        questions[4][2] = "Thunder breathing user";
        questions[4][3] = "Hit by a Thunder";
        questions[4][4] = "After holding sword hair changes";

        questions[5][0] = "How many siblings does Tanjiro have when they were alive?";
        questions[5][1] = "4";
        questions[5][2] = "5";
        questions[5][3] = "7";
        questions[5][4] = "6";

        questions[6][0] = "What is Rengoku's little brother's name?";
        questions[6][1] = "Senjuro";
        questions[6][2] = "Shinjuro";
        questions[6][3] = "Shiajuro";
        questions[6][4] = "Shinujuro";

        questions[7][0] = "What was the name of the drum demon who was removed from the Kizuki?";
        questions[7][1] = "Enmu";
        questions[7][2] = "Kyogai";
        questions[7][3] = "Nakime";
        questions[7][4] = "Mukago";

        questions[8][0] = "What eating contest did Tanjiro have with Giyu?";
        questions[8][1] = "Rice";
        questions[8][2] = "Soba";
        questions[8][3] = "Udon";
        questions[8][4] = "Dumplings";

        questions[9][0] = "What does Gyutaro's Blood Demon Art create?";
        questions[9][1] = "Shadow blades";
        questions[9][2] = "Sickles made of blood";
        questions[9][3] = "Exploding needles";
        questions[9][4] = "Sickles Strings";

        // ANSWERS
        answers[0][1] = "Nichirin";
        answers[1][1] = "Smell";
        answers[2][1] = "12";
        answers[3][1] = "9";
        answers[4][1] = "Hit by a Thunder";
        answers[5][1] = "5";
        answers[6][1] = "Senjuro";
        answers[7][1] = "Kyogai";
        answers[8][1] = "Udon";
        answers[9][1] = "Sickles made of blood";

        // OPTIONS
        opt1 = new JRadioButton();
        opt1.setBounds(170,390,620,30);
        opt1.setBackground(Color.WHITE);
        opt1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(170,430,620,30);
        opt2.setBackground(Color.WHITE);
        opt2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(170,470,620,30);
        opt3.setBackground(Color.WHITE);
        opt3.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(opt3);

        opt4  = new JRadioButton();
        opt4.setBounds(170,510,620,30);
        opt4.setBackground(Color.WHITE);
        opt4.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(opt4);

        groupoptions = new ButtonGroup();
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);
        groupoptions.add(opt4);

        next = new JButton("Next");
        next.setBounds(800,400,200,40);
        next.setFont(new Font("Tahoma", Font.PLAIN,20));
        next.setBackground(new Color(30,144,255));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        lifeline = new JButton("50-50 Lifeline");
        lifeline.setBounds(800,460,200,40);
        lifeline.setFont(new Font("Tahoma", Font.PLAIN,20));
        lifeline.setBackground(new Color(30,144,255));
        lifeline.setForeground(Color.WHITE);
        lifeline.addActionListener(this);
        add(lifeline);

        submit = new JButton("Submit");
        submit.setBounds(800,510,200,40);
        submit.setFont(new Font("Tahoma", Font.PLAIN,20));
        submit.setBackground(new Color(30,144,255));
        submit.setForeground(Color.WHITE);
        submit.setEnabled(false);
        submit.addActionListener(this);
        add(submit);

        start(count);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            repaint();
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);

            ans_given = 1;
            if (groupoptions.getSelection() != null) {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            } else {
                useranswers[count][0] = "";
            }

            if (count == 8) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }

            count++;
            start(count);

        } else if (ae.getSource() == lifeline) {
            String correctAnswer = answers[count][1];
            JRadioButton[] options = {opt1, opt2, opt3, opt4};

            ArrayList<JRadioButton> wrongOptions = new ArrayList<>();
            for (JRadioButton opt : options) {
                if (!opt.getText().equals(correctAnswer)) {
                    wrongOptions.add(opt);
                }
            }

            Collections.shuffle(wrongOptions);
            wrongOptions.get(0).setEnabled(false);
            wrongOptions.get(1).setEnabled(false);

            lifeline.setEnabled(false);

        } else if (ae.getSource() == submit) {
            ans_given = 1;
            if (groupoptions.getSelection() != null) {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            } else {
                useranswers[count][0] = "";
            }

            score = 0; // reset score before calculation
            for (int i = 0; i < useranswers.length; i++) {
                if (useranswers[i][0] != null && !useranswers[i][0].equals("")) {
                    if (useranswers[i][0].equals(answers[i][1])) {
                        score += 10;
                    }
                }
            }

            setVisible(false);
            new Score(name, score);
        }
    }

    public void paint(Graphics g) {
        super.paint(g);

        String time = "Time left - " + timer + " seconds";
        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma", Font.BOLD, 25));

        if (timer > 0) {
            g.drawString(time, 1010, 460);
        } else {
            g.drawString("Times up!!", 990, 370);
        }

        timer--;

        try {
            Thread.sleep(1000);
            repaint();
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (ans_given == 1) {
            ans_given = 0;
            timer = 15;
        } else if (timer < 0) {
            timer = 15;
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);

            if (count == 8) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }

            if (count == 9) { 
                if (groupoptions.getSelection() != null) {
                   useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                } else {
                    useranswers[count][0] = "";
                }

                score = 0;
                for (int i = 0; i < useranswers.length; i++) {
                    if (useranswers[i][0] != null && !useranswers[i][0].equals("")) {
                        if (useranswers[i][0].equals(answers[i][1])) {
                            score += 10;
                        }
                    }
                }

                setVisible(false);
                new Score(name, score);
            } else { 
                if (groupoptions.getSelection() != null) {
                   useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                } else {
                    useranswers[count][0] = "";
                }
                count++;
                start(count);
            }
        }

    }

    public void start(int count) {
        qno.setText("" + (count + 1) + ". ");
        question.setText(questions[count][0]);
        opt1.setText(questions[count][1]);
        opt1.setActionCommand(questions[count][1]);

        opt2.setText(questions[count][2]);
        opt2.setActionCommand(questions[count][2]);

        opt3.setText(questions[count][3]);
        opt3.setActionCommand(questions[count][3]);

        opt4.setText(questions[count][4]);
        opt4.setActionCommand(questions[count][4]);

        groupoptions.clearSelection();

        // Reset options in case lifeline was used before
        opt1.setEnabled(true);
        opt2.setEnabled(true);
        opt3.setEnabled(true);
        opt4.setEnabled(true);
    }

    public static void main(String[] args) {
        new Quiz("User");
    }
}
