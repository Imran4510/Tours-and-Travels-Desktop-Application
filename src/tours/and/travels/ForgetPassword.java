package tours.and.travels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ForgetPassword extends JFrame implements ActionListener{
    
    JTextField tfusername,tfname,tfquestion,tfanswer,tfpassword;
    JButton search,retrieve,back;
    ForgetPassword(){
        super("Tours and Travels");
        setBounds(350, 200, 850, 380);
	getContentPane().setBackground(new Color(255,190,11));
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/forgotpassword.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(580, 70, 200, 200);
        add(image);
        
	JPanel p1 = new JPanel();
	p1.setBounds(30, 30, 520, 280);
        p1.setLayout(null);
        p1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2),"Forgot Password"));
        p1.setBackground(new Color(255,190,11));
	add(p1);
        
        JLabel lblusername = new JLabel("Username");
	lblusername.setFont(new Font("Tahoma", Font.BOLD, 14));
	lblusername.setBounds(40, 25, 100, 25);
	p1.add(lblusername);
        
        tfusername = new JTextField();
	tfusername.setBorder(BorderFactory.createEmptyBorder());
	tfusername.setBounds(220, 25, 150, 25);
	p1.add(tfusername);
        
	search = new JButton("Search");
	search.setBounds(380, 25, 100, 25);
	search.setBackground(Color.WHITE);
        search.setForeground(new Color(255,190,11));
        search.addActionListener(this);
        search.setBorder(BorderFactory.createEmptyBorder());
        p1.add(search);
        
        JLabel lblname = new JLabel("Name");
	lblname.setFont(new Font("Tahoma", Font.BOLD, 14));
	lblname.setBounds(40, 65, 100, 25);
	p1.add(lblname);
        
        tfname = new JTextField();
	tfname.setBorder(BorderFactory.createEmptyBorder());
	tfname.setBounds(220, 65, 150, 25);
	p1.add(tfname);
        
        JLabel lblquestion = new JLabel("Security Question");
	lblquestion.setFont(new Font("Tahoma", Font.BOLD, 14));
	lblquestion.setBounds(40, 105, 150, 25);
	p1.add(lblquestion);
        
        tfquestion = new JTextField();
	tfquestion.setBorder(BorderFactory.createEmptyBorder());
	tfquestion.setBounds(220, 105, 150, 25);
	p1.add(tfquestion);
        
        JLabel lblanswer = new JLabel("Answer");
	lblanswer.setFont(new Font("Tahoma", Font.BOLD, 14));
	lblanswer.setBounds(40, 145, 150, 25);
	p1.add(lblanswer);
        
        tfanswer = new JTextField();
	tfanswer.setBorder(BorderFactory.createEmptyBorder());
	tfanswer.setBounds(220, 145, 150, 25);
	p1.add(tfanswer);
        
        retrieve = new JButton("Retrieve");
	retrieve.setBounds(380, 145, 100, 25);
	retrieve.setBackground(Color.WHITE);
        retrieve.setForeground(new Color(255,190,11));
        retrieve.addActionListener(this);
        retrieve.setBorder(BorderFactory.createEmptyBorder());
        p1.add(retrieve);

        JLabel lblpassword = new JLabel("Password");
	lblpassword.setFont(new Font("Tahoma", Font.BOLD, 14));
	lblpassword.setBounds(40, 185, 150, 25);
	p1.add(lblpassword);
        
        tfpassword = new JTextField();
	tfpassword.setBorder(BorderFactory.createEmptyBorder());
	tfpassword.setBounds(220, 185, 150, 25);
	p1.add(tfpassword);
        
        back = new JButton("Back");
	back.setBounds(150, 230, 100, 25);
	back.setBackground(Color.WHITE);
        back.setForeground(new Color(255,190,11));
        back.addActionListener(this);
        back.setBorder(BorderFactory.createEmptyBorder());
        p1.add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==search){
            
            try{
                String query="select * from account where username = '"+tfusername.getText()+"'";
                
                Conn c=new Conn();

                ResultSet rs=c.s.executeQuery(query);
                while(rs.next()){
                    tfname.setText(rs.getString("name"));
                    tfquestion.setText(rs.getString("security"));
                }
                }catch(Exception e){
                    e.printStackTrace();
                }
            
        }else if(ae.getSource()==retrieve){
            
            try{
                String query="select * from account where answer = '"+tfanswer.getText()+"' AND username = '"+tfusername.getText()+"'";
                
                Conn c=new Conn();

                ResultSet rs=c.s.executeQuery(query);
                while(rs.next()){
                    tfpassword.setText(rs.getString("password"));
                 
                }
                }catch(Exception e){
                    e.printStackTrace();
                }
            
        }else{
            setVisible(false);
            new Login();
        }
    }
    
    public static void main(String args[]){
        new ForgetPassword();
    }
}
