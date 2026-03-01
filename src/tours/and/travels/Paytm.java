package tours.and.travels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Paytm extends JFrame implements ActionListener {
    
    String username;
    JLabel labelusername, labelname;
    JTextField tfupiId, tfamount, tfdate;
    JButton payButton, backButton;
    JComboBox<String> upiApp;
    
    Paytm(String username) {
        super("Payment Page");
        this.username = username;
        setBounds(450, 200, 850, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 50, 150, 25);
        add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(220, 50, 150, 25);
        add(labelusername);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30, 90, 150, 25);
        add(lblname);
        
        labelname = new JLabel();
        labelname.setBounds(220, 90, 150, 25);
        add(labelname);
        
        JLabel lblupiApp = new JLabel("UPI App");
        lblupiApp.setBounds(30, 130, 150, 25);
        add(lblupiApp);
        
        upiApp = new JComboBox<>(new String[] {"Google Pay", "Paytm", "PhonePe", "Amazon Pay", "BHIM"});
        upiApp.setBounds(220, 130, 150, 25);
        upiApp.setBackground(Color.WHITE);
        add(upiApp);
        
        JLabel lblupiId = new JLabel("UPI ID");
        lblupiId.setBounds(30, 170, 150, 25);
        add(lblupiId);
        
        tfupiId = new JTextField();
        tfupiId.setBounds(220, 170, 150, 25);
        add(tfupiId);
        
        JLabel lblamount = new JLabel("Amount (₹)");
        lblamount.setBounds(30, 210, 150, 25);
        add(lblamount);
        
        tfamount = new JTextField();
        tfamount.setBounds(220, 210, 150, 25);
        add(tfamount);
        
        JLabel lbldate = new JLabel("Date (YYYY-MM-DD)");
        lbldate.setBounds(30, 250, 150, 25);
        add(lbldate);
        
        tfdate = new JTextField();
        tfdate.setBounds(220, 250, 150, 25);
        add(tfdate);
        
        payButton = new JButton("Pay");
        payButton.setBounds(70, 430, 100, 25);
        payButton.setBackground(new Color(255, 190, 11));
        payButton.setForeground(Color.WHITE);
        payButton.setBorder(BorderFactory.createEmptyBorder());
        payButton.addActionListener(this);
        add(payButton);
        
        backButton = new JButton("Back");
        backButton.setBounds(220, 430, 100, 25);
        backButton.setBackground(new Color(255, 190, 11));
        backButton.setForeground(Color.WHITE);
        backButton.setBorder(BorderFactory.createEmptyBorder());
        backButton.addActionListener(this);
        add(backButton);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/upi.png"));
        Image i2 = i1.getImage().getScaledInstance(400, 500, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 40, 450, 420);
        add(image);
        
        
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from account where username='"+username+"'");
            while (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelname.setText(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == payButton) {
            String username = labelusername.getText();
            String name = labelname.getText();
            String app = (String) upiApp.getSelectedItem();
            String upiId = tfupiId.getText();
            String amount = tfamount.getText();
            String date = tfdate.getText();
            
            if (upiId.isEmpty() || amount.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
                return;
            }
            
            try {
                Conn c=new Conn();
                String query = "insert into payments values('"+username+"', '"+name+"', '"+app+"', '"+upiId+"', '"+amount+"', '"+date+"')";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "UPI Payment Recorded Successfully!");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Payment(username);
        }
    }
    
    public static void main(String[] args) {
        new Paytm("");
    }
}
