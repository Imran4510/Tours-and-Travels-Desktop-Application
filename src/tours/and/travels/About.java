package tours.and.travels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class About extends JFrame implements ActionListener{
    
    About(){
        super("About");
        setBounds(600,200,500,550);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel l1=new JLabel("ABOUT");
        l1.setBounds(200,10,100,40);
        l1.setFont(new Font("Tahoma",Font.BOLD,20));
        l1.setForeground(Color.RED);
        add(l1);
        
        String s="About Project\n  "
                + "\nThe objective of the Travel and Tourism Management System"
                + "project is to develop a system that automates the processes "
                + "and activities of a travel and the purpose is to design a "
                + "system using which one can perform all operations related to "
                + "traveling.\n\n"
                + "This application will help in accessing the information related "
                + "to the travel to the particular destination with great ease. "
                + "The users can track the information related to their tours with "
                + "great ease through this application. The travel agency information "
                + "can also be obtained through this application.\n\n"
                + "Advantages of Project:"
                + "\nGives accurate information"
                + "\nSimplifies the manual work"
                + "\nIt minimizes the documentation related work"
                + "\nProvides up to date information"
                + "\nFriendly Environment by providing warning messages."
                + "\ntravelers details can be provided"
                + "\nbooking confirmation notification\n\n"
                +"The name HAI Travels because it works on three levels:\n" +
                "\n" +
                "It's Welcoming: It's pronounced exactly like the greeting \"Hi,\" which represents our agency's core philosophy. We want to be friendly, approachable, and welcoming to every person who wants to travel.\n" +
                "\n" +
                "It's an Acronym: 'HAI' also stands for 'Holidays, Adventures, and Itineraries.' This clearly explains our main services: we plan holidays, create custom adventures, and manage all the travel itineraries.\n" +
                "\n" +
                "It Suggests Quality: It also sounds like the word \"High,\" which represents our commitment to high-quality service and providing a top-level, premium experience for our customers.\"";
        
        TextArea area=new TextArea(s,10,40,Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20,100,450,300);
        add(area);
        
        JButton back=new JButton("Back");
        back.setBounds(200,420,100,25);
        back.setBackground(new Color(255,190,11));
        back.setForeground(Color.WHITE);
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae){
        
            setVisible(false);
        
    }
    
    public static void main(String arg[]){
        new About();
    }
}
