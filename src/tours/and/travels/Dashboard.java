package tours.and.travels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.Border;

public class Dashboard extends JFrame implements ActionListener{
    String username;
    JButton viewpackages,checkpackages,updatePersonalDetails,addPersonalDetails,viewPersonalDetails,bookpackages;
    JButton about,notepad,calculator,payments,viewhotels,destinations,bookhotel,viewBookhotel,deletePersonalDetails;
    
    Dashboard(String username){
        
        super("Tours and Travels");
        
        this.username=username;
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        
        JPanel p1=new JPanel();
        p1.setLayout(null);
        p1.setBackground(new  Color(51,51,51));
        p1.setBounds(0,0,1600,73);
        p1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        add(p1);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/dashboardw.png"));
        Image i2=i1.getImage().getScaledInstance(50, 50, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(5,2,70,70);
        p1.add(image); 
        
        JLabel heading = new JLabel("Dashboard");
        heading.setBounds(80,15,300,40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        p1.add(heading);
        
        JLabel Name = new JLabel("HAI TRAVELS");
        Name.setBounds(1270,11,250,50);
        Name.setHorizontalAlignment(JLabel.CENTER);
        Name.setVerticalAlignment(JLabel.CENTER);
        Name.setForeground(Color.WHITE);
        Border line=BorderFactory.createLineBorder(Color.WHITE,2);
        Border padding=BorderFactory.createEmptyBorder(10,10,10,10);
        Name.setBorder(BorderFactory.createCompoundBorder(line,padding));
        Name.setFont(new Font("Segoe UI",Font.BOLD,26));
        p1.add(Name);
        
        JPanel p2=new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(255,190,11));
        p2.setBounds(0,73,300,720);
        p2.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        add(p2);
        
        
        addPersonalDetails=new JButton("Add Personal Details");
        addPersonalDetails.setBounds(0,0,300,48);
        addPersonalDetails.setBackground(new Color(255,190,11));
        addPersonalDetails.setForeground(Color.WHITE);
        addPersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
        addPersonalDetails.setMargin(new Insets(0,0,0,60));
        addPersonalDetails.addActionListener(this);
        p2.add(addPersonalDetails);
        
        updatePersonalDetails=new JButton("Update Personal Details");
        updatePersonalDetails.setBounds(0,48,300,48);
        updatePersonalDetails.setBackground(new Color(255,190,11));
        updatePersonalDetails.setForeground(Color.WHITE);
        updatePersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
        updatePersonalDetails.setMargin(new Insets(0,0,0,30));
        updatePersonalDetails.addActionListener(this);
        p2.add(updatePersonalDetails);
        
        viewPersonalDetails=new JButton("View Details");
        viewPersonalDetails.setBounds(0,96,300,48);
        viewPersonalDetails.setBackground(new Color(255,190,11));
        viewPersonalDetails.setForeground(Color.WHITE);
        viewPersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
        viewPersonalDetails.setMargin(new Insets(0,0,0,130));
        viewPersonalDetails.addActionListener(this);
        p2.add(viewPersonalDetails);
        
        deletePersonalDetails=new JButton("Delete Personal Details");
        deletePersonalDetails.setBounds(0,144,300,48);
        deletePersonalDetails.setBackground(new Color(255,190,11));
        deletePersonalDetails.setForeground(Color.WHITE);
        deletePersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
        deletePersonalDetails.setMargin(new Insets(0,0,0,38));
        deletePersonalDetails.addActionListener(this);
        p2.add(deletePersonalDetails);
        
        checkpackages=new JButton("Check Package");
        checkpackages.setBounds(0,192,300,48);
        checkpackages.setBackground(new Color(255,190,11));
        checkpackages.setForeground(Color.WHITE);
        checkpackages.setFont(new Font("Tahoma",Font.PLAIN,20));
        checkpackages.setMargin(new Insets(0,0,0,110));
        checkpackages.addActionListener(this);
        p2.add(checkpackages);
        
        bookpackages=new JButton("Book Package");
        bookpackages.setBounds(0,240,300,48);
        bookpackages.setBackground(new Color(255,190,11));
        bookpackages.setForeground(Color.WHITE);
        bookpackages.setFont(new Font("Tahoma",Font.PLAIN,20));
        bookpackages.setMargin(new Insets(0,0,0,120));
        bookpackages.addActionListener(this);
        p2.add(bookpackages);
        
        viewpackages=new JButton("View Package");
        viewpackages.setBounds(0,288,300,48);
        viewpackages.setBackground(new Color(255,190,11));
        viewpackages.setForeground(Color.WHITE);
        viewpackages.setFont(new Font("Tahoma",Font.PLAIN,20));
        viewpackages.setMargin(new Insets(0,0,0,120));
        viewpackages.addActionListener(this);
        p2.add(viewpackages);
        
        viewhotels=new JButton("View Hotels");
        viewhotels.setBounds(0,336,300,48);
        viewhotels.setBackground(new Color(255,190,11));
        viewhotels.setForeground(Color.WHITE);
        viewhotels.setFont(new Font("Tahoma",Font.PLAIN,20));
        viewhotels.setMargin(new Insets(0,0,0,135));
        viewhotels.addActionListener(this);
        p2.add(viewhotels);
        
        bookhotel=new JButton("Book Hotel");
        bookhotel.setBounds(0,384,300,48);
        bookhotel.setBackground(new Color(255,190,11));
        bookhotel.setForeground(Color.WHITE);
        bookhotel.setFont(new Font("Tahoma",Font.PLAIN,20));
        bookhotel.setMargin(new Insets(0,0,0,145));
        bookhotel.addActionListener(this);
        p2.add(bookhotel);
        
        viewBookhotel=new JButton("View Booked Hotel");
        viewBookhotel.setBounds(0,432,300,48);
        viewBookhotel.setBackground(new Color(255,190,11));
        viewBookhotel.setForeground(Color.WHITE);
        viewBookhotel.setFont(new Font("Tahoma",Font.PLAIN,20));
        viewBookhotel.setMargin(new Insets(0,0,0,70));
        viewBookhotel.addActionListener(this);
        p2.add(viewBookhotel);
        
        destinations=new JButton("Destinations");
        destinations.setBounds(0,480,300,48);
        destinations.setBackground(new Color(255,190,11));
        destinations.setForeground(Color.WHITE);
        destinations.setFont(new Font("Tahoma",Font.PLAIN,20));
        destinations.setMargin(new Insets(0,0,0,125));
        destinations.addActionListener(this);
        p2.add(destinations);
        
        payments=new JButton("Payments");
        payments.setBounds(0,528,300,48);
        payments.setBackground(new Color(255,190,11));
        payments.setForeground(Color.WHITE);
        payments.setFont(new Font("Tahoma",Font.PLAIN,20));
        payments.setMargin(new Insets(0,0,0,155));
        payments.addActionListener(this);
        p2.add(payments);
        
        calculator=new JButton("Calculator");
        calculator.setBounds(0,576,300,48);
        calculator.setBackground(new Color(255,190,11));
        calculator.setForeground(Color.WHITE);
        calculator.setFont(new Font("Tahoma",Font.PLAIN,20));
        calculator.setMargin(new Insets(0,0,0,145));
        calculator.addActionListener(this);
        p2.add(calculator);
        
        notepad=new JButton("Notepad");
        notepad.setBounds(0,624,300,48);
        notepad.setBackground(new Color(255,190,11));
        notepad.setForeground(Color.WHITE);
        notepad.setFont(new Font("Tahoma",Font.PLAIN,20));
        notepad.setMargin(new Insets(0,0,0,155));
        notepad.addActionListener(this);
        p2.add(notepad);
        
        about=new JButton("About");
        about.setBounds(0,672,300,48);
        about.setBackground(new Color(255,190,11));
        about.setForeground(Color.WHITE);
        about.setFont(new Font("Tahoma",Font.PLAIN,20));
        about.setMargin(new Insets(0,0,0,175));
        about.addActionListener(this);
        p2.add(about);
        
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i5=i4.getImage().getScaledInstance(1650, 1000, Image.SCALE_DEFAULT);
        ImageIcon i6=new ImageIcon(i5);
        JLabel image1=new JLabel(i6);
        image1.setBounds(0,0,1650,1000);
        add(image1);
        
        JLabel text1=new JLabel("Tours And Travels Management System");
        text1.setBounds(450,80,1200,70);
        text1.setFont(new Font("Raleway",Font.PLAIN,55));
        text1.setForeground(Color.WHITE);
        image1.add(text1);
        
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource()==addPersonalDetails){
            new AddCustomer(username);
        }
        else if (ae.getSource()==viewPersonalDetails){
            new ViewCustomer(username);
        }
        else if (ae.getSource()==updatePersonalDetails){
            new UpdateCustomer(username);
        }
        else if (ae.getSource()==deletePersonalDetails){
            new DeleteDetails(username);
        }
        else if (ae.getSource()==checkpackages){
            new CheckPackage();
        }else if (ae.getSource()==bookpackages){
            new BookPackage(username);
        }else if (ae.getSource()==viewpackages){
            new ViewPackage(username);
        }else if (ae.getSource()==viewhotels){
            new CheckHotels();
        }else if (ae.getSource()==destinations){
            new Destinations();
        }else if (ae.getSource()==bookhotel){
            new BookHotel(username);
        }else if (ae.getSource()==viewBookhotel){
            new ViewBookedHotel(username);
        }else if (ae.getSource()==payments){
            new Payment(username);
        }else if (ae.getSource()==calculator){
            try{
                Runtime.getRuntime().exec("calc.exe");
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if (ae.getSource()==notepad){
            try{
                Runtime.getRuntime().exec("notepad.exe");
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if (ae.getSource()==about){
            new About();
        }
        
        
    }

    
    public static void main (String args[]){
        new Dashboard("");
    }
    
}