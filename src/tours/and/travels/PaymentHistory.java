package tours.and.travels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PaymentHistory extends JFrame implements ActionListener {

    JButton back;

    PaymentHistory(String username) {
        super("Payment History");
        setBounds(450, 180, 870, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 90, 150, 25);
        add(lblusername);

        JLabel labelusername = new JLabel();
        labelusername.setBounds(220, 90, 150, 25);
        add(labelusername);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30, 140, 150, 25);
        add(lblname);

        JLabel labelname = new JLabel();
        labelname.setBounds(220, 140, 150, 25);
        add(labelname);

        JLabel lblapp = new JLabel("UPI App");
        lblapp.setBounds(30, 190, 150, 25);
        add(lblapp);

        JLabel labelapp = new JLabel();
        labelapp.setBounds(220, 190, 150, 25);
        add(labelapp);

        JLabel lblupiId = new JLabel("UPI ID");
        lblupiId.setBounds(30, 240, 150, 25);
        add(lblupiId);

        JLabel labelupiId = new JLabel();
        labelupiId.setBounds(220, 240, 250, 25);
        add(labelupiId);

        JLabel lblamount = new JLabel("Amount (₹)");
        lblamount.setBounds(30, 290, 150, 25);
        add(lblamount);

        JLabel labelamount = new JLabel();
        labelamount.setBounds(220, 290, 150, 25);
        add(labelamount);

        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(30, 340, 150, 25);
        add(lbldate);

        JLabel labeldate = new JLabel();
        labeldate.setBounds(220, 340, 150, 25);
        add(labeldate);

        JLabel lblnote = new JLabel("Recent Payment Details");
        lblnote.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblnote.setBounds(30, 10, 300, 25);
        add(lblnote);

        back = new JButton("Back");
        back.setBounds(350, 450, 100, 25);
        back.setBackground(new Color(255, 190, 11));
        back.setForeground(Color.WHITE);
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/history.png"));
        Image i2 = i1.getImage().getScaledInstance(500, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(450, 40, 400, 400);
        add(image);

        
        try {
            Conn c = new Conn();
            String query = "select * from payments where username='"+username+"' ORDER BY date DESC LIMIT 1";
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelname.setText(rs.getString("name"));
                labelapp.setText(rs.getString("upi_app"));
                labelupiId.setText(rs.getString("upi_id"));
                labelamount.setText("₹ " + rs.getString("amount"));
                labeldate.setText(rs.getString("date"));
            } else {
                JOptionPane.showMessageDialog(null, "No payment history found for this user!");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Payment("");
    }

    public static void main(String[] args) {
        new PaymentHistory("");
    }
}
