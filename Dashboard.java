
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Dashboard implements ActionListener {

    JFrame frame = new JFrame();
    JButton button =new JButton("Manu");

    public Dashboard(){

        

        button.setBounds(250, 200,100 , 30);
        button.setBackground(new Color(0,153,0,200));
        button.setFocusable(true);
        button.addActionListener(this);
        


        frame.add(button);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(null);
        frame.setVisible(true);
    


        
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == button){
            frame.dispose();
            Res res  = new Res();
            
        }
        
        
        
    }
    
}
