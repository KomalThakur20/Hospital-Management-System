package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    Employee_info(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,990,590);
        panel.setBackground(new Color(162, 227, 245));
        panel.setLayout(null);
        add(panel);

        JTable  table=new JTable();
        table.setBounds(10,34,980,450);
        table.setBackground(new Color(162, 227, 245));
        table.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(table);


        try{

            conn c=new conn();
            String q="select * from EMP_INFO";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel label1=new JLabel("Name");
        label1.setFont(new Font("Tahoma",Font.BOLD,17));
        label1.setBounds(12,9,70,20);
        label1.setForeground(new Color(28, 107, 168));
        panel.add(label1);

        JLabel label2=new JLabel("Birth Date");
        label2.setFont(new Font("Tahoma",Font.BOLD,17));
        label2.setBounds(150,9,100,20);
        label2.setForeground(new Color(28, 107, 168));
        panel.add(label2);

        JLabel label3=new JLabel("Phone");
        label3.setFont(new Font("Tahoma",Font.BOLD,17));
        label3.setBounds(290,9,70,20);
        label3.setForeground(new Color(28, 107, 168));
        panel.add(label3);


        JLabel label4=new JLabel("Package");
        label4.setFont(new Font("Tahoma",Font.BOLD,17));
        label4.setBounds(430,9,100,20);
        label4.setForeground(new Color(28, 107, 168));
        panel.add(label4);


        JLabel label5=new JLabel("ID");
        label5.setFont(new Font("Tahoma",Font.BOLD,17));
        label5.setBounds(570,9,70,20);
        label5.setForeground(new Color(28, 107, 168));
        panel.add(label5);


        JLabel label6=new JLabel("UIDAI");
        label6.setFont(new Font("Tahoma",Font.BOLD,17));
        label6.setBounds(710,9,70,20);
        label6.setForeground(new Color(28, 107, 168));
        panel.add(label6);

        JLabel label7=new JLabel("Designation");
        label7.setFont(new Font("Tahoma",Font.BOLD,17));
        label7.setBounds(850,9,100,20);
        label7.setForeground(new Color(28, 107, 168));
        panel.add(label7);

        JButton button=new JButton("Back");
        button.setBounds(390,500,120,30);
        button.setBackground(new Color(28, 107, 168));
        button.setForeground(Color.WHITE);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(1000,600);
        setLocation(350,230);
        setLayout(null);
        setVisible(true);




    }

    public static void main(String[] args) {

        new Employee_info();

    }
}
