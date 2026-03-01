package tours.and.travels;

import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame implements Runnable{
    JProgressBar bar;
    Thread t;
    String username;
    
    public void run(){
        try{
            for(int i=1;i<=101;i++){
                int max =bar.getMaximum();
                int value=bar.getValue();
                
                if(value<max){
                    bar.setValue(bar.getValue()+1);
                }else{
                    setVisible(false);
                    new Dashboard(username);
                }
                Thread.sleep(50);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    Loading(String username){
        super("Tours and Travels");
        this.username=username;
        t=new Thread(this);
        
        setBounds(500,200,650,400);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel text=new JLabel("Tours and Travels Application");
        text.setFont(new Font("Raleway",Font.BOLD,35));
        text.setBounds(65,20,600,40);
        text.setForeground(new Color(255,190,11));
        add(text);
        
        bar = new JProgressBar();
        bar.setBounds(170,150,300,35);
        bar.setStringPainted(true);
        bar.setBackground(Color.WHITE);
        bar.setForeground(new Color(255, 190, 11));
        add(bar);
        
        JLabel loading=new JLabel("Loading, please wait...");
        loading.setFont(new Font("Raleway",Font.BOLD,16));
        loading.setBounds(260,185,150,30);
        loading.setForeground(Color.RED);
        add(loading);
        
        JLabel lblusername=new JLabel("Welcome " + username);
        lblusername.setFont(new Font("Raleway",Font.BOLD,16));
        lblusername.setBounds(20,310,400,40);
        lblusername.setForeground(new Color(255,190,11));
        add(lblusername);
        
        t.start();
        setVisible(true);
    }
    
    public static void main(String args[]){
        new Loading("");
    }
        
}
