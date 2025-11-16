package Gui;
import java.awt.*;
import java.io.File;
import javax.swing.*;

public class bookingsucceed extends JFrame {
    private Font FontITCKRIST;
    private Font FontTWCENMT;

    public bookingsucceed() {
        //setUpFont();
        setUpLookAndFeel();

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(550, 700));
        setLocationRelativeTo(null);
        setVisible(true);
        initComponents();
    }

    private void initComponents() {

        JPanel panelMain = new JPanel();
        panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));
        panelMain.setPreferredSize(new Dimension(440, 664));
        panelMain.setSize(new Dimension(440, 664));
        panelMain.setBackground(new Color(152, 154, 252));
        add(panelMain);

        JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.CENTER,0,30));
        panelTop.setMaximumSize(new Dimension(350,100));
        panelTop.setBackground(Color.BLUE);
        panelTop.setOpaque(false);

        JLabel labelBadmintonBooking = new JLabel("Badminton Booking");
        //labelBadmintonBooking.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)40));
        labelBadmintonBooking.setForeground(new Color(233, 235, 142));
        labelBadmintonBooking.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 30)); // NOI18N

        panelTop.add(labelBadmintonBooking);

        JPanel panelButtom = new JPanel(null);
        panelButtom.setMaximumSize(new Dimension(450,500));
        panelButtom.setBackground(Color.WHITE);

        JLabel labeltext = new JLabel("Your badminton booking is complete. ");
        //labelLogin.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)32));
        labeltext.setBounds(40, 100, 500, 40);
        labeltext.setFont(new java.awt.Font("Microsoft YaHei UI", 1,20));

        JLabel labeltext1 = new JLabel("Please pay at the counter in gym. ");
        //labelLogin.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)32));
        labeltext1.setBounds(50, 150, 500, 40);
        labeltext1.setFont(new java.awt.Font("Microsoft YaHei UI", 1,20));

        JLabel labeltext2 = new JLabel("Thank you ");
        //labelLogin.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)32));
        labeltext2.setBounds(165, 200, 500, 40);
        labeltext2.setFont(new java.awt.Font("Microsoft YaHei UI", 1,20));
        
        //textFieldEmail.addActionListener(new java.awt.event.ActionListener() {
        //    public void actionPerformed(java.awt.event.ActionEvent evt) {
        //    textFieldEmailjTextfield1ActionPerformed(evt);
        //  }
        //});
        
        JButton buttonOk = new JButton("OK");
        buttonOk.setBackground(new Color(41, 126, 255));
        //buttonExit.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        buttonOk.setForeground(Color.WHITE);
        buttonOk.setBounds(90, 300, 250, 40);

        buttonOk.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOkActionPerformed(evt);
            }
        });

        //JFrame = new JFrame(photo)
        //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));

        panelButtom.add(buttonOk);
        //panelButtom.add(panelIn);
        panelButtom.add(labeltext);
        panelButtom.add(labeltext1);
        panelButtom.add(labeltext2);
        
        panelMain.add(panelTop);
        panelMain.add(panelButtom);
        panelMain.add(Box.createVerticalStrut(10));

        revalidate();
        repaint();
    }

    private void setUpFont() {
        File fileTwCenMT = new File("./Font/TwCenMT.ttf");
        File fileITCKRIST = new File("./Font/ITCKRIST.ttf");
        try {
            FontITCKRIST = Font.createFont(Font.TRUETYPE_FONT, fileITCKRIST).deriveFont((int) 1);
            FontTWCENMT = Font.createFont(Font.TRUETYPE_FONT, fileTwCenMT).deriveFont((int) 0);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void setUpLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE,
                    null, ex);
        }
    }
    private void jButtonOkActionPerformed(java.awt.event.ActionEvent evt) {
        HistoryBooking historyBooking = new HistoryBooking();
        historyBooking.setVisible(true);
        dispose();
    }
    public static void main(String[] args) {
        new bookingsucceed();
    }
}
