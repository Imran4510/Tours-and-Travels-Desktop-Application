package tours.and.travels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Payment extends JFrame implements ActionListener{
    
    JButton pay,back,historyButton;
    String username;
    
    Payment(String username){
        super("Payment");
        this.username = username;
        setBounds(500,200,800,600);
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/paytm.jpeg"));
        Image i2=i1.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,800,600);
        add(image);
        
        pay=new JButton("Pay");
        pay.setBounds(240,0,80,40);
        pay.setBackground(new Color(255,190,11));
        pay.setForeground(Color.WHITE);
        pay.setBorder(BorderFactory.createEmptyBorder());
        pay.addActionListener(this);
        image.add(pay);
        
        historyButton=new JButton("Payment History");
        historyButton.setBounds(340,0,120,40);
        historyButton.setBackground(new Color(255, 190, 11));
        historyButton.setForeground(Color.WHITE);
        historyButton.setBorder(BorderFactory.createEmptyBorder());
        historyButton.addActionListener(this);
        image.add(historyButton);
        
        back=new JButton("Back");
        back.setBounds(480,0,80,40);
        back.setBackground(new Color(255,190,11));
        back.setForeground(Color.WHITE);
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        image.add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==pay){
            setVisible(false);
            new Paytm(username);
        }
        else if(ae.getSource()==historyButton){
            setVisible(false);
            new PaymentHistory(username);
        }
        else{
            setVisible(false);
        }
    }
    
    public static void main(String arg[]){
        new Payment("");
    }
}
