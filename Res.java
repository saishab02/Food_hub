
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
 
 
public class Res extends JFrame {
     Res(){

        setTitle("Searching");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,700);
        //setBackground(Color.black);
        setResizable(false);
        com();
        setVisible(true);
 
       
    }
 
    private void com(){
 
         JPanel h= new JPanel();
        h.setLayout(null);
 
        ImageIcon im1= new ImageIcon("image2.jpg");
        JLabel j2= new JLabel(im1);
        ImageIcon im2= new ImageIcon("image1.jpg");
        JLabel j3= new JLabel(im2);

        ImageIcon im3 = new ImageIcon("image3.jpg");
        JLabel j4 = new JLabel(im3);

        JLabel e=new JLabel("Burger");
        JLabel open=new JLabel("Pizza");

        JLabel off = new JLabel("coffee");

        JTextField txt = new JTextField();
        JButton Sear=new JButton("Search");
        JButton logout = new JButton("logout");
 
        Sear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent en) {
                String searchFood= txt.getText().toLowerCase();
                boolean checkBur=e.getText().toLowerCase().contains(searchFood);
                e.setVisible(checkBur);
                j2.setVisible(checkBur);
                boolean checkPizz=open.getText().toLowerCase().contains(searchFood);
                open.setVisible(checkPizz);
                j3.setVisible(checkPizz);



                boolean checkcof=off.getText().toLowerCase().contains(searchFood);
                off.setVisible(checkcof);
                j4.setVisible(checkcof);
            }
        });

    logout.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e){
            System.exit(0);
        }
    });
 
 
       
        j2.setBounds(10,120,400,200);
        j3.setBounds(500,120,400,200);
        j4.setBounds(250, 120, 400, 200);
        e.setBounds(170,330,80,25);
        open.setBounds(680,330,80,25);
        off.setBounds(450,330,80,25);
        txt.setBounds(100,600,150,25);
        Sear.setBounds(270,600,80,25);
        logout.setBounds(370, 600, 100, 25);
        
 
       
 
 
        //add
        h.add(Sear);
        h.add(txt);
        h.add(open);
        h.add(e);
        h.add(off);
        h.add(j2);
        h.add(j3);
        h.add(j4);
        h.add(logout);
 
 
        add(h);
 
    }
    ///public static void main (String [] args){
        //Res se=new Res();
        //se.setVisible(true);

    
 
 
    }
//}





    
    











