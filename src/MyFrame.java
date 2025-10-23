import javax.swing.*;
import java.awt.*;

public class MyFrame extends JFrame {
    MyFrame(){
        this.setDefaultCloseOperation(this.EXIT_ON_CLOSE);
        this.setSize(600,400);
        JPanel head=new JPanel();
        JLabel heading =new JLabel();
        heading.setText("BLOOD DONATION MANAGEMENT SYSTEM");

        Dimension btnsize=new Dimension(100,40);

        JPanel main=new JPanel(new BorderLayout());
        JPanel options = new JPanel();
        //options.setBackground(Color.yellow);
        options.setLayout(new BoxLayout(options, BoxLayout.Y_AXIS));
        options.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        options.setBorder(BorderFactory.createTitledBorder("CONTROLS"));


        options.add(Box.createVerticalGlue());
        JButton regbtn=new JButton("Register");
        JButton recbtn=new JButton("Recorded");
        JButton dltbtn=new JButton("Delete");
        JButton invenbtn=new JButton("Inventory");
        JButton clearbtn=new JButton("Clear");
        clearbtn.setPreferredSize(btnsize);
        clearbtn.setMinimumSize(btnsize);
        clearbtn.setMaximumSize(btnsize);
        regbtn.setPreferredSize(btnsize);
        regbtn.setMaximumSize(btnsize);
        regbtn.setMinimumSize(btnsize);
        recbtn.setMinimumSize(btnsize);
        recbtn.setMaximumSize(btnsize);
        recbtn.setPreferredSize(btnsize);
        dltbtn.setPreferredSize(btnsize);
        dltbtn.setMaximumSize(btnsize);
        dltbtn.setMinimumSize(btnsize);
        invenbtn.setMinimumSize(btnsize);
        invenbtn.setMaximumSize(btnsize);
        invenbtn.setPreferredSize(btnsize);


        options.add(regbtn);
        options.add(Box.createVerticalStrut(10));
        options.add(recbtn);
        options.add(Box.createVerticalStrut(10));
        options.add(dltbtn);
        options.add(Box.createVerticalStrut(10));
        options.add(invenbtn);
        options.add(Box.createVerticalStrut(10));
        options.add(clearbtn);
        options.add(Box.createVerticalGlue());
        head.add(heading);
        main.add(head,BorderLayout.NORTH);
        main.add(options,BorderLayout.WEST);

        this.add(main);
        this.setVisible(true);




    }

}
