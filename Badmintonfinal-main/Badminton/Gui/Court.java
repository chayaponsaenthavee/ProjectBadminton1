package Gui;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedWriter; // สำหรับการเขียนไฟล์แบบบัฟเฟอร์
import java.io.File;     // สำหรับการเขียนไฟล์
import java.io.FileWriter;    // สำหรับจัดการข้อผิดพลาด I/O
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;


public class Court extends JFrame {
      

    private Font FontITCKRIST;
    private Font FontTWCENMT;

    private JComboBox<String> ComboBoxDay;
    private JComboBox<String> ComboBoxMonth;
    private JComboBox<String> ComboBoxYear;
    private JComboBox<String> ComboBoxCourt;

    private JCheckBox CheckBoxtime1;
    private JCheckBox CheckBoxtime2;
    private JCheckBox CheckBoxtime3;
    private JCheckBox CheckBoxtime4;
    private JCheckBox CheckBoxtime5;

    private static final String BOOKING_FILE = System.getProperty("user.dir") + File.separator + "Booking.txt";
   
    public Court() {
        //setUpFont();
        setUpLookAndFeel();

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(550, 700));
        setLocationRelativeTo(null);
        setVisible(true);
        initComponents();
        ComboBoxMonth.addActionListener(e -> updateDaysInMonth());
        ComboBoxYear.addActionListener(e -> updateDaysInMonth());
        updateBookedTimes();
        ComboBoxMonth.addActionListener(e -> {
        updateDaysInMonth();
        updateBookedTimes();
        });
        ComboBoxYear.addActionListener(e -> {
        updateDaysInMonth();
        updateBookedTimes();
        });
        ComboBoxDay.addActionListener(e -> updateBookedTimes());
        ComboBoxCourt.addActionListener(e -> updateBookedTimes());
        updateDaysInMonth(); 
        setVisible(true); 
    }
    private void updateBookedTimes() {
    JCheckBox[] timeCheckBoxes = {CheckBoxtime1, CheckBoxtime2, CheckBoxtime3, CheckBoxtime4, CheckBoxtime5};

    // รีเซ็ตกลับเป็นค่าเริ่มต้นก่อน
    for (JCheckBox cb : timeCheckBoxes) {
        cb.setEnabled(true);
        cb.setForeground(Color.BLACK);
    }

    String day = (String) ComboBoxDay.getSelectedItem();
    String month = (String) ComboBoxMonth.getSelectedItem();
    String year = (String) ComboBoxYear.getSelectedItem();
    String court = (String) ComboBoxCourt.getSelectedItem();

    if (day == null || month == null || year == null || court == null) {
        return;
    }

    String date = day + " " + month + ", " + year;

    File file = new File(BOOKING_FILE);
    if (!file.exists()) return;

    try (java.util.Scanner scanner = new java.util.Scanner(file)) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.contains(date) && line.contains("COURT: " + court)) {
                for (JCheckBox cb : timeCheckBoxes) {
                    if (line.contains(cb.getText())) {
                        cb.setEnabled(false);
                        cb.setForeground(Color.RED);
                    }
                }
            }
        }
    } catch (IOException ex) {
        ex.printStackTrace();
    }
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

        JButton buttonReturn = new JButton("Return");
        buttonReturn.setBackground(new Color(41, 126, 255));
        buttonReturn.setForeground(Color.WHITE);
        //buttonRegister.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)14));
        buttonReturn.setBounds(48, 450, 100, 40);

        buttonReturn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                UserPic userPic = new UserPic();
                userPic.setVisible(true);
                dispose();
                 }
            });
        JPanel panelIn = new JPanel(null);
        panelIn.setBackground(new Color(213, 217, 223));
        panelIn.setBounds(40, 60, 370, 300);
        
        JLabel labelMonth = new JLabel("Month : ");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelMonth.setBounds(10, 1, 1050, 50);
        labelMonth.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
        
        JLabel labelDay = new JLabel("Day : ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelDay.setBounds(230, 5, 100, 40);
        labelDay.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        JLabel labelYear = new JLabel("Year : ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelYear.setBounds(230, 50, 250, 40);
        labelYear.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        JLabel labelCourt = new JLabel("Court : ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelCourt.setBounds(230, 105, 250, 40);
        labelCourt.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        JLabel labelTime = new JLabel("Time : ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelTime.setBounds(10, 105, 250, 40);
        labelTime.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        ComboBoxDay = new JComboBox<>();
        // ลบการกำหนดค่าเริ่มต้นออก เพราะจะให้ฟังก์ชัน updateDaysInMonth() จัดการ
       /* ComboBoxDay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" })); */
        ComboBoxDay.setBounds(270, 12, 50, 30);
        ComboBoxDay.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12));

        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        ComboBoxDay.setBounds(270, 12, 50, 30);
        ComboBoxDay.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12));

        
        ComboBoxMonth = new JComboBox<>();
        ComboBoxMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE", "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER"}));
        ComboBoxMonth.setBounds(75, 12, 100, 30);
        ComboBoxMonth.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12));

        // เปลี่ยนชื่อ ComboBoxYear เป็น comboBoxyear
        ComboBoxYear = new JComboBox<>();
        ComboBoxYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029"})); // ลบ " " ออก
        ComboBoxYear.setBounds(275, 57, 70, 30);
        ComboBoxYear.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12));

        ComboBoxCourt = new JComboBox<>();
        ComboBoxCourt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5"}));
        ComboBoxCourt.setBounds(287, 110, 50, 30);
        ComboBoxCourt.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 12));

         // เรียกอัปเดตวันที่เริ่มต้น (เดือนแรก)
        updateDaysInMonth();

        // เมื่อเปลี่ยนเดือนหรือปี → อัปเดตจำนวนวัน
        ComboBoxMonth.addActionListener(e -> updateDaysInMonth());
        ComboBoxYear.addActionListener(e -> updateDaysInMonth());

        CheckBoxtime1 = new JCheckBox("16:00-17:00");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        CheckBoxtime1.setBounds(60, 100, 150, 50);
        CheckBoxtime1.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
        
        CheckBoxtime2 = new JCheckBox("17:00-18:00");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        CheckBoxtime2.setBounds(60, 130, 150, 50);
        CheckBoxtime2.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
            
        CheckBoxtime3 = new JCheckBox("18:00-19:00");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        CheckBoxtime3.setBounds(60, 160, 150, 50);
        CheckBoxtime3.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        CheckBoxtime4 = new JCheckBox("19:00-20:00");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        CheckBoxtime4.setBounds(60, 190, 150, 50);
        CheckBoxtime4.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        CheckBoxtime5 = new JCheckBox("20:00-21:00");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        CheckBoxtime5.setBounds(60, 220, 150, 50);
        CheckBoxtime5.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));


        // *** การกำหนดค่า CheckBox เพื่อใช้ Logic "จองได้คนละ 2 ชั่วโมง" ***
        // นี่คือหลักการที่ควรทำ:
        // 1. สร้าง Group ของ CheckBox เพื่อจำกัดการเลือก (ยังไม่ได้ทำในโค้ดนี้)
        // 2. ใช้ Event Listener เพื่อตรวจสอบว่ามีการเลือกเกิน 2 ชั่วโมง (หรือ 2 CheckBox) หรือไม่
        
        // ตัวอย่าง Event Listener สำหรับ CheckBox (เลือกได้สูงสุด 2 ช่อง)
        ActionListener timeSelectionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JCheckBox[] checkBoxes = {CheckBoxtime1, CheckBoxtime2, CheckBoxtime3, CheckBoxtime4, CheckBoxtime5,};
                int selectedCount = 0;
                for (JCheckBox cb : checkBoxes) {
                    if (cb.isSelected()) {
                        selectedCount++;
                    }
                }
                
                // เงื่อนไขจากรูปภาพข้อ 3: "จองเวลาได้คนละ 2 ชั่วโมง"
                if (selectedCount > 2) {
                    // ถ้าเลือกเกิน 2 ชั่วโมง ให้ยกเลิกการเลือกช่องล่าสุดที่เพิ่งถูกเลือกไป
                    ((JCheckBox)e.getSource()).setSelected(false);
                    JOptionPane.showMessageDialog(Court.this, 
                        "You can only book a maximum of 2 hours.", 
                        "Booking Limit", 
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        };

        // เพิ่ม Listener ให้กับ CheckBox เวลา
        CheckBoxtime1.addActionListener(timeSelectionListener);
        CheckBoxtime2.addActionListener(timeSelectionListener);
        CheckBoxtime3.addActionListener(timeSelectionListener);
        CheckBoxtime4.addActionListener(timeSelectionListener);
        CheckBoxtime5.addActionListener(timeSelectionListener);
        


        panelIn.add(labelMonth);
        panelIn.add(labelDay);
        panelIn.add(labelYear);
        panelIn.add(labelCourt);
        panelIn.add(labelTime);
        panelIn.add(CheckBoxtime1);
        panelIn.add(CheckBoxtime2);
        panelIn.add(CheckBoxtime3);
        panelIn.add(CheckBoxtime4);
        panelIn.add(CheckBoxtime5);
        panelIn.add(ComboBoxMonth);
        panelIn.add(ComboBoxDay);
        panelIn.add(ComboBoxYear);
        panelIn.add(ComboBoxCourt);
        
        
        JLabel labelNote2 = new JLabel("Note : A time slot that is red means it has already been reserved.");
        labelNote2.setForeground(new Color(255, 0, 0));
        labelNote2.setBounds(40, 360, 400, 40);
        labelNote2.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 11)); // NOI18N

        
        JButton buttonConfirm = new JButton("Confirm");
        buttonConfirm.setBackground(new Color(41, 126, 255));
        //buttonOk.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        buttonConfirm.setForeground(Color.WHITE);
        buttonConfirm.setBounds(90, 400, 250, 40);

         // --- Event Listener สำหรับปุ่ม Confirm (บันทึกและตรวจสอบการจอง) ---
        buttonConfirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveBooking();
            }
        });

        panelButtom.add(buttonReturn);
        panelButtom.add(buttonConfirm);
        panelButtom.add(panelIn);
        panelButtom.add(labelNote2);
        
        panelMain.add(panelTop);
        panelMain.add(panelButtom);
        panelMain.add(Box.createVerticalStrut(10));

        revalidate();
        repaint();

        
    }
// ฟังก์ชันตรวจสอบปีอธิกสุรทิน (Leap Year)
    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    
    /**
     * อัปเดตจำนวนวันใน JComboBoxDay ให้ถูกต้องตามเดือนและปีที่เลือก
     * เงื่อนไขจากรูปภาพ: ข้อ 1. เลือกวัน/เดือน/ปี
     */
    private void updateDaysInMonth() {
        // ต้องมีการตรวจสอบว่ามีการเลือกหรือไม่ก่อน เพราะอาจจะมีการเรียกใช้ขณะที่ JComboBox ว่าง
        if (ComboBoxMonth.getSelectedItem() == null || ComboBoxYear.getSelectedItem() == null) {
            return;
        }
        
        String month = (String) ComboBoxMonth.getSelectedItem();
        // ปลอดภัยกว่าที่จะใช้ try-catch ในการแปลง String เป็น Integer
        int year;
        try {
            year = Integer.parseInt((String) ComboBoxYear.getSelectedItem());
        } catch (NumberFormatException e) {
            return; // หยุดการทำงานถ้าแปลงปีไม่ได้
        }

        int days = 31; // ค่า default

        switch(month) {
            case "APRIL":
            case "JUNE":
            case "SEPTEMBER":
            case "NOVEMBER":
                days = 30;
                break;
            case "FEBRUARY": // แก้จาก FEBURARY เป็น FEBRUARY
                days = isLeapYear(year) ? 29 : 28; // รองรับปีอธิกสุรทิน
                break;
            case "JANUARY":
            case "MARCH":
            case "MAY":
            case "JULY":
            case "AUGUST":
            case "OCTOBER":
            case "DECEMBER":
                days = 31;
                break;
            default:
                days = 31; // สำหรับกรณีที่ไม่ตรง
        }

        // เก็บค่าวันเดิมที่ถูกเลือกไว้
        String currentDay = (String) ComboBoxDay.getSelectedItem();
        
        ComboBoxDay.removeAllItems();
        for (int i = 1; i <= days; i++) {
            ComboBoxDay.addItem(String.valueOf(i));
        }
        
        // พยายามเลือกวันเดิมกลับมา หากวันเดิมมีอยู่จริงในเดือนใหม่
        if (currentDay != null) {
             try {
                 int currentDayInt = Integer.parseInt(currentDay);
                 if (currentDayInt <= days) {
                     ComboBoxDay.setSelectedItem(currentDay);
                 } else {
                     // ถ้าวันเดิมเกินจำนวนวันของเดือนใหม่ ให้เลือกวันสุดท้ายของเดือนใหม่แทน
                     ComboBoxDay.setSelectedItem(String.valueOf(days));
                 }
             } catch (NumberFormatException ex) {
                 // ไม่ทำอะไรถ้าวันเดิมไม่ใช่ตัวเลข
             }
        }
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
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE,
                    null, ex);
        }
        
    }
    
private void saveBooking() {
        JCheckBox[] timeCheckBoxes = {CheckBoxtime1, CheckBoxtime2, CheckBoxtime3, CheckBoxtime4, CheckBoxtime5};
        List<String> selectedTimes = new ArrayList<>();
        
        for (JCheckBox cb : timeCheckBoxes) {
            if (cb.isSelected()) {
                selectedTimes.add(cb.getText());
            }
        }

        if (selectedTimes.isEmpty() || ComboBoxDay.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, 
                "Please select the day and at least one time slot.", 
                "Missing Selection", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. รวบรวมข้อมูลทั้งหมด
        String day = (String) ComboBoxDay.getSelectedItem();
        String month = (String) ComboBoxMonth.getSelectedItem();
        String year = (String) ComboBoxYear.getSelectedItem();
        String date = day + " " + month + ", " + year;
        String court = (String) ComboBoxCourt.getSelectedItem();
        String timesString = String.join(", ", selectedTimes);
        
        String bookingRecord = String.format("DATE: %s | COURT: %s | TIME(s): %s\n", date, court, timesString);

        // 3. บันทึกข้อมูลลงในไฟล์ bookings.txt
        File file = new File(BOOKING_FILE);
        
        try {
            // **ตรวจสอบและสร้างไฟล์ถ้าไม่มี**
            if (!file.exists()) {
                file.createNewFile();
            }
            
            // ใช้ try-with-resources เพื่อให้มั่นใจว่า BufferedWriter ถูกปิดเสมอ
            // true ใน FileWriter หมายถึงการเพิ่มข้อมูลต่อท้าย (Append)
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                writer.write(bookingRecord);
            }
            
            JOptionPane.showMessageDialog(this, 
                "Booking Confirmed! Details saved to file:\n" + file.getAbsolutePath(), 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // ล้างการเลือกเวลาหลังจองสำเร็จ
            for (JCheckBox cb : timeCheckBoxes) {
                cb.setSelected(false);
            }
            
        } catch (IOException ex) {
            // แสดงข้อผิดพลาดที่ชัดเจนขึ้น
            JOptionPane.showMessageDialog(this, 
                "Error saving booking. Check file permissions or disk space:\n" + ex.getMessage(), 
                "File Write Error", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }

        bookingsucceed bookingsucceed = new bookingsucceed();
        bookingsucceed.setVisible(true);
        dispose();
    }
    
    public static void main(String[] args) {
        // แนะนำให้ใช้ SwingUtilities.invokeLater() ในโค้ด Swing เสมอ
        SwingUtilities.invokeLater(() -> new Court());
    }
}