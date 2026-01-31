package hospital.management.system;


import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ALL_Patient_Info extends JFrame {

    ALL_Patient_Info(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,598);
        panel.setBackground(new Color(252, 232, 255));
        panel.setLayout(null);
        add(panel);

        JTable table=new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(252, 232, 255));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);


        try{

            conn c = new conn();
            String q="select * from Patient_info";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel label1=new JLabel("ID");
        label1.setBounds(13,11,100,14);
        label1.setForeground(new Color(28, 107, 168));
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label1);

        JLabel label2=new JLabel("Number");
        label2.setBounds(125,11,100,14);
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        label2.setForeground(new Color(28, 107, 168));
        panel.add(label2);

        JLabel label3=new JLabel("Name");
        label3.setBounds(235,11,100,14);
        label3.setFont(new Font("Tahoma",Font.BOLD,16));
        label3.setForeground(new Color(28, 107, 168));
        panel.add(label3);


        JLabel label4=new JLabel("Gender");
        label4.setBounds(348,11,100,14);
        label4.setFont(new Font("Tahoma",Font.BOLD,16));
        label4.setForeground(new Color(28, 107, 168));
        panel.add(label4);


        JLabel label5=new JLabel("Disease");
        label5.setBounds(460,11,100,14);
        label5.setFont(new Font("Tahoma",Font.BOLD,16));
        label5.setForeground(new Color(28, 107, 168));
        panel.add(label5);

        JLabel label6=new JLabel("Room");
        label6.setBounds(574,11,100,14);
        label6.setFont(new Font("Tahoma",Font.BOLD,16));
        label6.setForeground(new Color(28, 107, 168));
        panel.add(label6);


        JLabel label7=new JLabel("Time");
        label7.setBounds(685,11,100,14);
        label7.setFont(new Font("Tahoma",Font.BOLD,16));
        label7.setForeground(new Color(28, 107, 168));
        panel.add(label7);

        JLabel label8=new JLabel("Deposite");
        label8.setBounds(800,11,100,14);
        label8.setFont(new Font("Tahoma",Font.BOLD,16));
        label8.setForeground(new Color(28, 107, 168));
        panel.add(label8);

        JButton back=new JButton("Back");
        back.setBounds(350,500,120,30);
        back.setBackground(new Color(28, 107, 168));
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });



        setUndecorated(true);
        setSize(900,600);
        setLayout(null);
        setLocation(300,200);
        setVisible(true);

    }

    public static void main(String[] args) {

        new ALL_Patient_Info();

    }
}
