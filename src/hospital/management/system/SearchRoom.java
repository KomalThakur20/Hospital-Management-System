package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame {

    Choice choice;
    JTable table;

    SearchRoom(){

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 650);
        panel.setBackground(new Color(199, 213, 235));
        panel.setLayout(null);
        add(panel);

        JLabel For=new JLabel("Search For Room");
        For.setBounds(250, 11, 186, 31);
        For.setForeground(new Color(10, 27, 74));
        For.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(For);


        JLabel status=new JLabel("Status :");
        status.setBounds(10, 73, 120, 20);
        status.setForeground(Color.BLACK);
        status.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(status);

        choice=new Choice();
        choice.setBounds(150, 73, 150, 30);
        choice.add("Available");
        choice.add("Occupied");
        panel.add(choice);

        table=new JTable();
        table.setBounds(0, 187, 700, 380);
        table.setBackground(new Color(199, 213, 235));
        table.setForeground(Color.BLACK);
        panel.add(table);

        try{

            conn c=new conn();
            String q="select * from Room";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }


        JLabel Roomno=new JLabel("Room Number");
        Roomno.setBounds(1, 162, 150, 20);
        Roomno.setForeground(Color.black);
        Roomno.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(Roomno);

        JLabel available=new JLabel("Availability");
        available.setBounds(176, 162, 150, 20);
        available.setForeground(Color.BLACK);
        available.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(available);

        JLabel price=new JLabel("Price");
        price.setBounds(352, 162, 150, 20);
        price.setForeground(Color.BLACK);
        price.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel Bed=new JLabel("Bed Type");
        Bed.setBounds(525, 162, 150, 20);
        Bed.setForeground(Color.BLACK);
        Bed.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(Bed);


        JButton Search=new JButton("Search");
        Search.setBounds(180, 590, 120, 30);
        Search.setBackground(new Color(28, 107, 168));
        Search.setForeground(Color.WHITE);
        panel.add(Search);
        Search.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q="select * from Room where Availability = '"+choice.getSelectedItem()+"'";
                try{

                    conn c =new conn();
                    ResultSet resultSet=c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton Back=new JButton("Back");
        Back.setBounds(400, 590, 120, 30);
        Back.setBackground(new Color(28, 107, 168));
        Back.setForeground(Color.WHITE);
        panel.add(Back);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });



        setUndecorated(true);
        setSize(700,660);
        setLayout(null);
        setLocation(450,100);
        setVisible(true);


    }

    public static void main(String args[]) {

        new SearchRoom();
    }

}
