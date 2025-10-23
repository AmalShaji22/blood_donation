import javax.swing.*;
import java.awt.*;


public void main(String[] args) {
    JFrame test = new JFrame();
    test.setLayout(new BorderLayout());
    test.setSize(500, 400);
    test.setDefaultCloseOperation(test.DISPOSE_ON_CLOSE);
    test.setTitle("Donor registration");
    JLabel ltilte = new JLabel("Enter donor details");
    JPanel extra=new JPanel(new GridLayout(4,1,10,10));
    JTable table=new JTable();
    table.setBackground(Color.blue);
    extra.setBackground(Color.pink);
    JPanel udetail = new JPanel();
    udetail.setLayout(new GridLayout(7, 2, 10, 10));
    udetail.setBorder(BorderFactory.createTitledBorder("Enter donor details"));
    JTextField uname = new JTextField();
    JTextField age = new JTextField();
    JComboBox bldgrp = new JComboBox(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
    JTextField phno = new JTextField();
    JTextField address = new JTextField();
    JTextField date = new JTextField();
    JButton submit =new JButton("Submit");
    JButton reset =new JButton("Reset");

    udetail.add(new JLabel("Name:"));
    udetail.add(uname);
    udetail.add(new JLabel("Age:"));
    udetail.add(age);
    udetail.add(new JLabel("Blood Group:"));
    udetail.add(bldgrp);
    udetail.add(new JLabel("Phone number:"));
    udetail.add(phno);
    udetail.add(new JLabel("Address:"));
    udetail.add(address);
    udetail.add(new JLabel("Date:"));
    udetail.add(date);
    udetail.add(submit);
    udetail.add(reset);
    extra.add(table);
    test.add(udetail,BorderLayout.CENTER);
    test.add(extra,BorderLayout.SOUTH);
    test.setVisible(true);
}
