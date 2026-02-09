import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JTable;
import java.awt.BorderLayout;
import javax.swing.table.DefaultTableModel;

public class GymGUI implements ActionListener{
    //Instance variables which can be accessed by all methods within a class
    private JFrame frame; // Main application window
    private JPanel panel;// Main container panel
    private JLabel GUI,Id,name,location,phone,email,gender,DOB, membershipStartDate,referralSource,paidAmount,removalReason,trainersName ,operationId,discountAmount,premiumPlanCharge,regularPlan;
    private JTextField idTextField,nameTextField,locationTextField,phoneTextField,emailTextField,referralSourceTextField,
    paidAmountTextField,removalReasonTextField,trainersNameTextField,premiumPlanChargeTextField,
    operationIdTextField,discountAmountTextField,regularPlanTextField;
    private JComboBox<String> dobYearComboBox,dobMonthComboBox,dobDayComboBox;
    private JRadioButton maleRadioButton,femaleRadioButton;
    private JComboBox<String> msYearComboBox,msMonthComboBox,msDayComboBox,planComboBox;
    private JButton regularMember,premiumMember,activateMembership,deactivateMembership,markAttendance,revertRegularMember,revertPremiumMember,clear1,clear2;
    private JButton displayRegularMember,displayPremiumMember,add1,add2;
    private JButton upgradePlan,calculateDiscount,payDueAmount;
    private JButton saveToFile,readFromFile;
    private ArrayList<GymMember> members; //list to atore all gym members
    /* Constructor for GymGUI class.
     * Initializes the main application window and sets up all components
     */
    public  GymGUI(){
        members=new ArrayList<GymMember>();
        frame=new JFrame("GymGUI");
        panel=new JPanel();
        frame.add(panel);
        frame.setSize(800,800);
        frame.setVisible(true);
        frame.setResizable(true);
        panel.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        panel.setBackground(new Color(255,255,204));;

        GUI=new JLabel("Gym Membership Plans");
        GUI.setFont(new Font("Comic Sans MS",Font.BOLD,40));
        GUI.setForeground(Color.BLACK);
        GUI.setBounds(495, 50, 450, 50);
        panel.add(GUI);

        operationId=new JLabel("Operation ID:");
        operationId.setBounds(600, 700, 200, 30);
        panel.add(operationId);
        operationIdTextField=new JTextField();
        operationIdTextField.setBounds(680, 700, 150, 30);
        panel.add(operationIdTextField);

        //Creating a button
        regularMember=new JButton("Add Regular Member");
        regularMember.setBounds(200, 200, 200, 40);
        regularMember.setBackground(new Color(255,102,102));
        regularMember.setForeground(Color.WHITE);
        regularMember.addActionListener(this);//Register
        panel.add(regularMember);

        premiumMember=new JButton("Add Premium Member");
        premiumMember.setBounds(1000, 200, 200,40);
        premiumMember.setBackground(new Color(255,102,102));
        premiumMember.setForeground(Color.WHITE);
        premiumMember.addActionListener(this);
        panel.add(premiumMember);

        activateMembership=new JButton("Activate Membership");
        activateMembership.setBounds(200, 270, 200, 40);
        activateMembership.setBackground(new Color(255,102,102));
        activateMembership.setForeground(Color.WHITE);
        activateMembership.addActionListener(this);
        panel.add(activateMembership);

        deactivateMembership=new JButton("Deactivate Membership");
        deactivateMembership.setBounds(1000, 270, 200, 40);
        deactivateMembership.setBackground(new Color(255,102,102));
        deactivateMembership.setForeground(Color.WHITE);
        deactivateMembership.addActionListener(this);
        panel.add(deactivateMembership);

        markAttendance=new JButton("Mark Attendance");
        markAttendance.setBounds(200, 340, 200, 40);
        markAttendance.setBackground(new Color(255,102,102));
        markAttendance.setForeground(Color.WHITE);
        markAttendance.addActionListener(this);
        panel.add(markAttendance);

        upgradePlan=new JButton("Upgrade Plan");
        upgradePlan.setBounds(1000, 340, 200, 40);
        upgradePlan.setBackground(new Color(255,102,102));
        upgradePlan.setForeground(Color.WHITE);
        upgradePlan.addActionListener(this);
        panel.add(upgradePlan);

        calculateDiscount=new JButton("Calculate Discount");
        calculateDiscount.setBounds(200, 410, 200, 40);
        calculateDiscount.setBackground(new Color(255,102,102));
        calculateDiscount.setForeground(Color.WHITE);
        calculateDiscount.addActionListener(this);
        panel.add(calculateDiscount);

        revertRegularMember=new JButton("Revert Regular Member");
        revertRegularMember.setBounds(1000, 410, 200, 40);
        revertRegularMember.setBackground(new Color(255,102,102));
        revertRegularMember.setForeground(Color.WHITE);
        revertRegularMember.addActionListener(this);
        panel.add(revertRegularMember);

        revertPremiumMember=new JButton("Revert Premium Member");
        revertPremiumMember.setBounds(200, 480, 200, 40);
        revertPremiumMember.setBackground(new Color(255,102,102));
        revertPremiumMember.setForeground(Color.WHITE);
        revertPremiumMember.addActionListener(this);
        panel.add(revertPremiumMember);

        payDueAmount=new JButton("Pay Due Amount");
        payDueAmount.setBounds(1000, 480, 200, 40);
        payDueAmount.setBackground(new Color(255,102,102));
        payDueAmount.setForeground(Color.WHITE);
        payDueAmount.addActionListener(this);
        panel.add(payDueAmount);

        displayRegularMember=new JButton("Display Regular Members");
        displayRegularMember.setBounds(200, 550, 200, 40);
        displayRegularMember.setBackground(new Color(255,102,102));
        displayRegularMember.setForeground(Color.WHITE);
        displayRegularMember.addActionListener(this);
        panel.add(displayRegularMember);

        displayPremiumMember=new JButton("Display Premium Members");
        displayPremiumMember.setBounds(1000, 550, 200, 40);
        displayPremiumMember.setBackground(new Color(255,102,102));
        displayPremiumMember.setForeground(Color.WHITE);
        displayPremiumMember.addActionListener(this);
        panel.add(displayPremiumMember);

        saveToFile=new JButton("Save To File");
        saveToFile.setBounds(200, 620, 200,40);
        saveToFile.setBackground(new Color(255,102,102));
        saveToFile.setForeground(Color.WHITE);
        saveToFile.addActionListener(this);
        panel.add(saveToFile);

        readFromFile=new JButton("Read From File");
        readFromFile.setBounds(1000, 620, 200,40);
        readFromFile.setBackground(new Color(255,102,102));
        readFromFile.setForeground(Color.WHITE);
        readFromFile.addActionListener(this);
        panel.add(readFromFile);

    }

    /**
     * Handles action events from all buttons in the application.
     * @param e The ActionEvent object containing event details
     */
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==clear1){
            clear1Fields();
        }
        if(e.getSource()==clear2){
            clear2Fields();
        }
        else if (e.getSource() == regularMember) {
            addRegularFrame();
        } else if (e.getSource() == premiumMember) {
            addPremiumFrame();
        }else if(e.getSource()==add1){
            addRegularMember();
        }else if(e.getSource()==add2){
            addPremiumMember();
        }
        else if(e.getSource()==activateMembership){
            activateMembership();
        }
        else if(e.getSource()==deactivateMembership){
            deactivateMembership();
        }
        else if(e.getSource()==markAttendance){
            markAttendance();
        }
        else if(e.getSource()==revertRegularMember){
            revertRegularMember();
        }
        else if(e.getSource()==revertPremiumMember){
            revertPremiumMember();
        }
        else  if(e.getSource()==displayRegularMember){
            displayMembers(true);
        } else  if(e.getSource()==displayPremiumMember){
            displayMembers(false);
        }else if(e.getSource()==upgradePlan){
            upgradePlan();
        }else if(e.getSource()==calculateDiscount){
            calculateDiscount();
        }else if(e.getSource()==payDueAmount){
            payDueAmount();
        }else if(e.getSource()==saveToFile){
            saveToFile();
        }else if(e.getSource()==readFromFile){
            readFromFile();
        }
    }

    //Creating a frame for regular members

    private void addRegularFrame(){
        frame=new JFrame("GymGUI");
        panel=new JPanel();
        frame.add(panel);
        frame.setSize(800,800);
        frame.setVisible(true);
        frame.setResizable(true);
        panel.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        panel.setBackground(new Color(255,255,204));;

        GUI=new JLabel("Regular Members");
        GUI.setFont(new Font("Arial",Font.BOLD,24));
        GUI.setForeground(Color.BLACK);
        GUI.setBounds(600, 0, 400, 40);
        panel.add(GUI);

        Id=new JLabel("ID:");
        Id.setBounds(50, 100,300, 30);
        panel.add(Id);
        idTextField=new JTextField();
        idTextField.setBounds(80, 100, 350, 30);
        panel.add(idTextField);

        name=new JLabel("Name:");
        name.setBounds(520, 100, 200, 30);
        panel.add(name);
        nameTextField=new JTextField();
        nameTextField.setBounds(570, 100, 350,30);
        panel.add(nameTextField);

        location=new JLabel("Location:");
        location.setBounds(1000, 100, 200, 30);
        panel.add(location);
        locationTextField=new JTextField();
        locationTextField.setBounds(1080, 100, 350,30);
        panel.add(locationTextField);

        phone=new JLabel("Phone:");
        phone.setBounds(50, 200, 200, 30);
        panel.add(phone);
        phoneTextField=new JTextField();
        phoneTextField.setBounds(100, 200, 350,30);
        panel.add(phoneTextField);

        email=new JLabel("Email:");
        email.setBounds(520, 200, 200, 30);
        panel.add(email);
        emailTextField=new JTextField();
        emailTextField.setBounds(570, 200, 350,30);
        panel.add(emailTextField);

        gender=new JLabel("Gender:");
        gender.setBounds(1010, 200, 200, 30);
        panel.add(gender);
        maleRadioButton=new JRadioButton("Male");
        maleRadioButton.setBounds(1070, 200, 70,30);
        panel.add(maleRadioButton);
        femaleRadioButton=new JRadioButton("Female");
        femaleRadioButton.setBounds(1175, 200, 70,30);
        panel.add(femaleRadioButton);
        ButtonGroup group=new ButtonGroup();
        group.add(maleRadioButton);
        group.add(femaleRadioButton);

        DOB =new JLabel("DOB:");
        DOB.setBounds(50, 300,200,30);
        panel.add(DOB);

        String[] years=new String[76];
        for(int i=0;i<years.length;i++){//gives date from 1950 to 2025
            years[i]=String.valueOf(1950+i);
        }
        dobYearComboBox=new JComboBox<>(years);
        dobYearComboBox.setBounds(90, 300, 90, 30);
        panel.add(dobYearComboBox);
        dobMonthComboBox=new JComboBox<>(new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"});
        dobMonthComboBox.setBounds(190, 300, 70, 30);
        panel.add(dobMonthComboBox);
        String[] days=new String[31];
        for(int i=0;i<days.length;i++){//provides 31 days
            days[i]=String.valueOf(i+1);
        }
        dobDayComboBox=new JComboBox<>(days);
        dobDayComboBox.setBounds(270, 300, 50, 30);
        panel.add(dobDayComboBox);

        membershipStartDate =new JLabel("Membership Start Date:");
        membershipStartDate.setBounds(520, 300,200,30);
        panel.add(membershipStartDate);
        msYearComboBox=new JComboBox<>(years);
        msYearComboBox.setBounds(670, 300, 90, 30);
        panel.add(msYearComboBox);
        msMonthComboBox=new JComboBox<>(new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"});
        msMonthComboBox.setBounds(770, 300, 70, 30);
        panel.add(msMonthComboBox);
        msDayComboBox=new JComboBox<>(days);
        msDayComboBox.setBounds(850, 300, 50, 30);
        panel.add(msDayComboBox);

        referralSource=new JLabel("Referral Source:");
        referralSource.setBounds(1000, 300, 100, 30);
        panel.add(referralSource);
        referralSourceTextField=new JTextField();
        referralSourceTextField.setBounds(1100, 300, 330,30);
        panel.add(referralSourceTextField);

        paidAmount=new JLabel("Paid Amount:");
        paidAmount.setBounds(50, 400, 250, 30);
        panel.add(paidAmount);
        paidAmountTextField=new JTextField();
        paidAmountTextField.setBounds(140, 400,330, 30);
        panel.add(paidAmountTextField);

        removalReason=new JLabel("Removal Reason:");
        removalReason.setBounds(520, 400, 200, 30);
        panel.add(removalReason);
        removalReasonTextField=new JTextField();
        removalReasonTextField.setBounds(630, 400, 330,30);
        panel.add(removalReasonTextField);

        JLabel plan =new JLabel("Plan:");
        plan.setBounds(1000, 400,200,30);
        panel.add(plan);
        planComboBox=new JComboBox<>(new String[]{"Basic","Standard","Deluxe"});
        planComboBox.setBounds(1050, 400, 90, 30);
        panel.add(planComboBox);

        regularPlan=new JLabel("Regular Plan Price:");
        regularPlan.setBounds(50, 500, 200, 30);
        panel.add(regularPlan);
        regularPlanTextField=new JTextField("6500");
        regularPlanTextField.setBounds(170, 500, 200,30);
        regularPlanTextField.setEditable(false);
        panel.add(regularPlanTextField);

        add1=new JButton("ADD");
        add1.setBounds(550, 600, 100, 40);
        add1.setBackground(new Color(255,102,102));
        add1.setForeground(Color.WHITE);
        add1.addActionListener(this);
        panel.add(add1);

        clear1=new JButton("Clear");
        clear1.setBounds(700,600,100,40);
        clear1.setBackground(new Color(255,102,102));
        clear1.setForeground(Color.WHITE);
        clear1.addActionListener(this);
        panel.add(clear1);

    }

    //Creating a frame for premium members

    private void addPremiumFrame(){
        frame=new JFrame("GymGUI");
        panel=new JPanel();
        frame.add(panel);
        frame.setSize(800,800);
        frame.setVisible(true);
        frame.setResizable(true);
        panel.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        panel.setBackground(new Color(255,255,204));;

        GUI=new JLabel("Premium Members");
        GUI.setFont(new Font("Arial",Font.BOLD,24));
        GUI.setForeground(Color.BLACK);
        GUI.setBounds(600, 0, 400, 40);
        panel.add(GUI);

        Id=new JLabel("ID:");
        Id.setBounds(50, 100,300, 30);
        panel.add(Id);
        idTextField=new JTextField();
        idTextField.setBounds(80, 100, 350, 30);
        panel.add(idTextField);

        name=new JLabel("Name:");
        name.setBounds(520, 100, 200, 30);
        panel.add(name);
        nameTextField=new JTextField();
        nameTextField.setBounds(570, 100, 350,30);
        panel.add(nameTextField);

        location=new JLabel("Location:");
        location.setBounds(1000, 100, 200, 30);
        panel.add(location);
        locationTextField=new JTextField();
        locationTextField.setBounds(1080, 100, 350,30);
        panel.add(locationTextField);

        phone=new JLabel("Phone:");
        phone.setBounds(50, 200, 200, 30);
        panel.add(phone);
        phoneTextField=new JTextField();
        phoneTextField.setBounds(100, 200, 350,30);
        panel.add(phoneTextField);

        email=new JLabel("Email:");
        email.setBounds(520, 200, 200, 30);
        panel.add(email);
        emailTextField=new JTextField();
        emailTextField.setBounds(570, 200, 350,30);
        panel.add(emailTextField);

        gender=new JLabel("Gender:");
        gender.setBounds(1010, 200, 200, 30);
        panel.add(gender);
        maleRadioButton=new JRadioButton("Male");
        maleRadioButton.setBounds(1070, 200, 70,30);
        panel.add(maleRadioButton);
        femaleRadioButton=new JRadioButton("Female");
        femaleRadioButton.setBounds(1175, 200, 70,30);
        panel.add(femaleRadioButton);
        ButtonGroup group=new ButtonGroup();
        group.add(maleRadioButton);
        group.add(femaleRadioButton);

        DOB =new JLabel("DOB:");
        DOB.setBounds(50, 300,200,30);
        panel.add(DOB);
        String[] years=new String[76];
        for(int i=0;i<years.length;i++){
            years[i]=String.valueOf(1950+i);
        }
        dobYearComboBox=new JComboBox<>(years);
        dobYearComboBox.setBounds(90, 300, 90, 30);
        panel.add(dobYearComboBox);
        dobMonthComboBox=new JComboBox<>(new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"});
        dobMonthComboBox.setBounds(190, 300, 70, 30);
        panel.add(dobMonthComboBox);

        String[] days=new String[31];
        for(int i=0;i<days.length;i++){
            days[i]=String.valueOf(i+1);
        }
        dobDayComboBox=new JComboBox<>(days);
        dobDayComboBox.setBounds(270, 300, 50, 30);
        panel.add(dobDayComboBox);

        membershipStartDate =new JLabel("Membership Start Date:");
        membershipStartDate.setBounds(520, 300,200,30);
        panel.add(membershipStartDate);
        msYearComboBox=new JComboBox<>(years);
        msYearComboBox.setBounds(670, 300, 90, 30);
        panel.add(msYearComboBox);
        msMonthComboBox=new JComboBox<>(new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"});
        msMonthComboBox.setBounds(770, 300, 70, 30);
        panel.add(msMonthComboBox);
        msDayComboBox=new JComboBox<>(days);
        msDayComboBox.setBounds(850, 300, 50, 30);
        panel.add(msDayComboBox);

        paidAmount=new JLabel("Paid Amount:");
        paidAmount.setBounds(1010, 300, 250, 30);
        panel.add(paidAmount);
        paidAmountTextField=new JTextField();
        paidAmountTextField.setBounds(1100, 300,330, 30);
        panel.add(paidAmountTextField);

        trainersName=new JLabel("Personal Trainer:");
        trainersName.setBounds(50, 400, 200, 30);
        panel.add(trainersName);
        trainersNameTextField=new JTextField();
        trainersNameTextField.setBounds(160, 400, 320,30);
        panel.add(trainersNameTextField);

        premiumPlanCharge=new JLabel("Premium Plan Charge:");
        premiumPlanCharge.setBounds(520, 400, 200, 30);
        panel.add(premiumPlanCharge);
        premiumPlanChargeTextField=new JTextField("50000");
        premiumPlanChargeTextField.setBounds(660, 400, 200,30);
        premiumPlanChargeTextField.setEditable(false);
        panel.add(premiumPlanChargeTextField);

        discountAmount=new JLabel("Discount Amount:");
        discountAmount.setBounds(1010, 400, 200, 30);
        panel.add(discountAmount);
        discountAmountTextField=new JTextField("10%");
        discountAmountTextField.setBounds(1130, 400, 200,30);
        discountAmountTextField.setEditable(false);
        panel.add(discountAmountTextField);

        add2=new JButton("ADD");
        add2.setBounds(550, 600, 100, 40);
        add2.setBackground(new Color(255,102,102));
        add2.setForeground(Color.WHITE);
        add2.addActionListener(this);
        panel.add(add2);

        clear2=new JButton("Clear");
        clear2.setBounds(700,600,100,40);
        clear2.setBackground(new Color(255,102,102));
        clear2.setForeground(Color.WHITE);
        clear2.addActionListener(this);
        panel.add(clear2);
    }

    /**
     * Adds a new regular member to the system after validating input data.
     */
    private void addRegularMember() {

        try {
            int id = Integer.parseInt(idTextField.getText());
            if (isIdDuplicate(id)) {
                showError("Member ID already exists. Please use a unique ID.");
                return;
            }

            String name = nameTextField.getText();
            String location = locationTextField.getText();
            String phone = phoneTextField.getText();
            String email = emailTextField.getText();

            String gender = "";
            if (maleRadioButton.isSelected()) {
                gender = "Male";
            } else if (femaleRadioButton.isSelected()) {
                gender = "Female";
            } else {
                showError("Please select a gender");
                return;
            }

            String dobYear = (String) dobYearComboBox.getSelectedItem();
            String dobMonth = (String) dobMonthComboBox.getSelectedItem();
            String dobDay = (String) dobDayComboBox.getSelectedItem();
            String DOB = dobDay + "-" + dobMonth + "-" + dobYear;

            String msYear = (String) msYearComboBox.getSelectedItem();
            String msMonth = (String) msMonthComboBox.getSelectedItem();
            String msDay = (String) msDayComboBox.getSelectedItem();
            String membershipStartDate = msDay + "-" + msMonth + "-" + msYear;

            String referralSource = referralSourceTextField.getText();

            if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || referralSource.isEmpty()) {
                showError("Please fill all the required fields");
                return;/* Check whether a required textfield is empty or not*/
            }

            // Create RegularMember object
            RegularMember member = new RegularMember(id, name, location, phone, email, gender, DOB, membershipStartDate, referralSource);

            // Add to members list
            members.add(member);

            // Show success message
            showMessage("Regular member added successfully!");

        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric ID");
        } catch (Exception ex) {
            showError("Error adding regular member: " + ex.getMessage());
        }
    }

    /**
     * Adds a new premium member to the system after validating input data.
     */
    private void addPremiumMember() {
        try {
            int id = Integer.parseInt(idTextField.getText());

            // Check for duplicate ID
            if (isIdDuplicate(id)) {
                showError("Member ID already exists. Please use a unique ID.");
                return;
            }

            String name = nameTextField.getText();
            String location = locationTextField.getText();
            String phone = phoneTextField.getText();
            String email = emailTextField.getText();

            String gender = "";
            if (maleRadioButton.isSelected()) {
                gender = "Male";
            } else if (femaleRadioButton.isSelected()) {
                gender = "Female";
            } else {
                showError("Please select a gender");
                return;
            }

            String dobYear = (String) dobYearComboBox.getSelectedItem();
            String dobMonth = (String) dobMonthComboBox.getSelectedItem();
            String dobDay = (String) dobDayComboBox.getSelectedItem();
            String DOB = dobDay + "-" + dobMonth + "-" + dobYear;

            String msYear = (String) msYearComboBox.getSelectedItem();
            String msMonth = (String) msMonthComboBox.getSelectedItem();
            String msDay = (String) msDayComboBox.getSelectedItem();
            String membershipStartDate = msDay + "-" + msMonth + "-" + msYear;

            String personalTrainer = trainersNameTextField.getText();

            if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || personalTrainer.isEmpty()) {
                showError("Please fill in all the required fields");
                return; /* Check whether a required textfield is empty or not*/
            }

            // Create PremiumMember object
            PremiumMember member = new PremiumMember(id, name, location, phone, email, gender, DOB, membershipStartDate, personalTrainer);

            // Add to members list
            members.add(member);

            // Show success message
            showMessage("Premium member added successfully!");

        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric ID");
        } catch (Exception ex) {
            showError("Error adding premium member: " + ex.getMessage());
        }
    }
    //Activate Membership
    private void activateMembership(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            GymMember member=findMemberById(id);

            if(member!=null){
                member.activateMembership();
                showMessage("Membership activated successfully for ID:"+id);
            }
            else{
                showError("No member found with ID:"+id);
            }
        }catch(NumberFormatException ex){
            showError("Please enter a valid numeric ID");
        }
    }
    //Deactivate membership
    private void deactivateMembership(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            GymMember member=findMemberById(id);
            if(member!=null){
                member.deactivateMembership();
                showMessage("Membership deactivated successfully for ID:"+id);
            }
            else{
                showError("No member found with ID:"+id);
            }
        }
        catch(NumberFormatException ex){
            showError("Please enter a valid numeric ID");
        }
    }
    //Mark Attendance
    private void markAttendance(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            GymMember member=findMemberById(id);
            if(member==null){
                showError("No member found with ID:"+id);
            } else if(!member.getActiveStatus()){
                showError("Cannot mark attendance for inactive member");
                return;
            }else{
                member.markAttendance();
                showMessage("Attendance marked successfully for ID:"+id);
            }
        }
        catch(NumberFormatException ex){
            showError("Please enter a valid numeric ID");
        }
    }
    //Revert Regular Member
    private void revertRegularMember(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            String removalReason=removalReasonTextField.getText();
            if(removalReason.isEmpty()){
                showError("Please enter a removal reason");
                return;
            }
            GymMember member=findMemberById(id);
            if(member==null){
                showError("No member found with ID:"+id);
                return;
            }else if(!(member instanceof RegularMember)){
                showError("Member with ID "+id+" is not a regular member");
                return;
            }else{
                ((RegularMember)member).revertRegularMember(removalReason);
                showMessage("Regular member reverted successfully");
            }
        }catch(NumberFormatException ex){
            showError("Please enter a valid numeric ID");
        }
    }
    //Revert premium member
    private void revertPremiumMember(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            GymMember member=findMemberById(id);
            if(member==null){
                showError("No member found with ID:"+id);
                return;
            }else if(!(member instanceof PremiumMember)){
                showError("Member with ID "+id+" is not a premium member");
                return;
            }else{
                ((PremiumMember)member).revertPremiumMember();
                showMessage("Premium member reverted successfully");
            }
        }catch(NumberFormatException ex){
            showError("Please enter a valid numeric ID");
        }
    }

    /* Displays either regular or premium members in a scrollable text area.
    displayRegular If true, displays regular members; if false, 
    displays premium members.*/

    private void displayMembers(boolean displayRegular) {
        JFrame displayFrame = new JFrame(displayRegular ? "Regular Members" : "Premium Members");
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        StringBuilder sb = new StringBuilder();
        boolean found = false;

        // Iterate through all members and display relevant ones
        for (GymMember member : members) {
            if ((displayRegular && member instanceof RegularMember) || 
            (!displayRegular && member instanceof PremiumMember)) {
                found = true;

                // Common GymMember attributes
                sb.append("ID: ").append(member.getId()).append("\n");
                sb.append("Name: ").append(member.getName()).append("\n");
                sb.append("Location: ").append(member.getLocation()).append("\n");
                sb.append("Phone: ").append(member.getPhone()).append("\n");
                sb.append("Email: ").append(member.getEmail()).append("\n");
                sb.append("Gender: ").append(member.getGender()).append("\n");
                sb.append("Date of Birth: ").append(member.getDOB()).append("\n");
                sb.append("Membership Start Date: ").append(member.getMembershipStartDate()).append("\n");
                sb.append("Attendance: ").append(member.getAttendance()).append("\n");
                sb.append("Loyalty Points: ").append(member.getLoyaltyPoints()).append("\n");
                sb.append("Status: ").append(member.getActiveStatus() ? "Active" : "Inactive").append("\n");

                // Member type specific details
                if (member instanceof RegularMember) {
                    RegularMember rm = (RegularMember) member;
                    sb.append("\n--- Regular Member Details ---\n");
                    sb.append("Referral Source: ").append(rm.getReferralSource()).append("\n");
                    sb.append("Attendance Limit: ").append(rm.getAttendanceLimit()).append("\n");
                    sb.append("Current Plan: ").append(rm.getPlan()).append("\n");
                    sb.append("Price: ").append(rm.getPrice()).append("\n");
                    sb.append("Eligible for Upgrade: ").append(rm.getIsEligibleForUpgrade() ? "Yes" : "No").append("\n");
                    if (!rm.getRemovalReason().isEmpty()) {
                        sb.append("Removal Reason: ").append(rm.getRemovalReason()).append("\n");
                    }
                } 
                else if (member instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) member;
                    sb.append("\n--- Premium Member Details ---\n");
                    sb.append("Personal Trainer: ").append(pm.getPersonalTrainer()).append("\n");
                    sb.append("Premium Charge: ").append(pm.getPremiumCharge()).append("\n");
                    sb.append("Paid Amount: ").append(pm.getPaidAmount()).append("\n");
                    sb.append("Full Payment Made: ").append(pm.getIsFullPayment() ? "Yes" : "No").append("\n");
                    sb.append("Discount Amount: ").append(pm.getDiscountAmount()).append("\n");
                    double remainingAmount = pm.getPremiumCharge() - pm.getPaidAmount();
                    sb.append("Remaining Amount: ").append(remainingAmount).append("\n");
                }

                sb.append("\n--------------------------------\n\n");
            }
        }

        // Display message if no members found
        if (!found) {
            sb.append("No ").append(displayRegular ? "regular" : "premium").append(" members found");
        }

        textArea.setText(sb.toString());
        displayFrame.add(scrollPane);
        displayFrame.setSize(600, 500); // Increased size to accommodate more information
        displayFrame.setVisible(true);
    }

    //This method check the duplicate id
    private boolean isIdDuplicate(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return true;
            }
        }
        return false;
    }

    //This method find the id
    private GymMember findMemberById(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    private void clear1Fields() {
        // Clear all text fields
        idTextField.setText("");
        nameTextField.setText("");
        locationTextField.setText("");
        phoneTextField.setText("");
        emailTextField.setText("");
        referralSourceTextField.setText("");
        paidAmountTextField.setText("");
        removalReasonTextField.setText("");

        // Clear radio buttons
        ButtonGroup group=new ButtonGroup();
        group.add(maleRadioButton);
        group.add(femaleRadioButton);
        group.clearSelection();

        // Reset combo boxes to first item
        dobYearComboBox.setSelectedIndex(0);
        dobMonthComboBox.setSelectedIndex(0);
        dobDayComboBox.setSelectedIndex(0);
        msYearComboBox.setSelectedIndex(0);
        msMonthComboBox.setSelectedIndex(0);
        msDayComboBox.setSelectedIndex(0);
        planComboBox.setSelectedIndex(0);
    }

    private void clear2Fields() {
        // Clear all text fields
        idTextField.setText("");
        nameTextField.setText("");
        locationTextField.setText("");
        phoneTextField.setText("");
        emailTextField.setText("");
        paidAmountTextField.setText("");
        trainersNameTextField.setText("");

        // Clear radio buttons
        ButtonGroup group=new ButtonGroup();
        group.add(maleRadioButton);
        group.add(femaleRadioButton);
        group.clearSelection();

        // Reset combo boxes to first item
        dobYearComboBox.setSelectedIndex(0);
        dobMonthComboBox.setSelectedIndex(0);
        dobDayComboBox.setSelectedIndex(0);
        msYearComboBox.setSelectedIndex(0);
        msMonthComboBox.setSelectedIndex(0);
        msDayComboBox.setSelectedIndex(0);
    }

    //Method to upgrade the plan
    private void upgradePlan(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            GymMember member= findMemberById(id);

            if(member==null){
                showError("No member found with the ID:"+id);
                return;
            }
            if(!(member instanceof RegularMember)){
                showError("Member with ID " +id+" is not a regular member");
                return;
            }
            if(!member.getActiveStatus()){
                showError("Cannot upgrade plan for inactive member");
                return;
            }

            String newPlan=(String) planComboBox.getSelectedItem();
            if(newPlan==null || newPlan.isEmpty()){
                showError("Please select a plan to upgrade");
                return;
            }
            String result=((RegularMember) member).upgradePlan(newPlan.toLowerCase());
            showMessage(result);
        }catch(NumberFormatException e){
            showError("Please enter a valid numeric ID");
        }
    }

    //Method to calculate the discount
    private void calculateDiscount(){
        try{
            int id=Integer.parseInt(operationIdTextField.getText());
            GymMember member= findMemberById(id);

            if(member==null){
                showError("No member found with the ID: "+id);
                return;
            }
            if(member instanceof PremiumMember){
                String result = ((PremiumMember)member).calculateDiscount();
                showMessage(result);
            }
            if(!(member instanceof PremiumMember)){
                showError("Member with ID" +id+ "is not a premium member");
                return;
            }
            //Call the calculate discount method
            ((PremiumMember) member).calculateDiscount();
            double discount=((PremiumMember) member).getDiscountAmount();
            if(discount>0){
                showMessage("Discount calculated successfully! Discount amount:"+discount);
            }else{
                showMessage("No discount available. Member must pay full amount first.");
            }
        }catch(NumberFormatException e){
            showError("Please enter a valid numeric ID");
        }
    }

    /*
    Processes payment for a premium member's due amount.
    Validates input, checks member status, processes payment, and displays receipt.
     */
    private void payDueAmount() {
        try {
            int id = Integer.parseInt(operationIdTextField.getText().trim());
            double amount = Double.parseDouble(paidAmountTextField.getText().trim());

            if (amount <= 0) {
                showError("Payment amount must be positive");
                return;
            }

            GymMember member = findMemberById(id);
            if (member == null) {
                showError("No member found with ID: " + id);
                return;
            }

            if (!(member instanceof PremiumMember)) {
                showError("Only premium members can use this feature");
                return;
            }

            // Process payment and get result message
            PremiumMember premiumMember = (PremiumMember) member;

            String result = premiumMember.payDueAmount(amount);

            // Generate detailed receipt
            String receipt = "Payment Receipt\n" +
                "----------------\n" +
                "Member ID: " + id + "\n" +
                "Name: " + member.getName() + "\n" +
                "Payment Amount: ₹" + String.format("%.2f", amount) + "\n" +
                "----------------\n" +
                result + "\n" +
                "----------------\n" +
                "New Balance:\n" +
                "Paid: ₹" + String.format("%.2f", premiumMember.getPaidAmount()) + "\n" +
                "Remaining: ₹" + String.format("%.2f", 
                    (premiumMember.getPremiumCharge() - premiumMember.getPaidAmount()));

            if (premiumMember.getIsFullPayment()) {
                receipt += "\n\n★ You are now qualify for 10% discount!";
            }

            showMessage(receipt);

            paidAmountTextField.setText("");// Clear payment field after successful transaction
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers\n" +
                "ID must be integer\n" +
                "Amount must be decimal number");
        }
    }

    /*
    Saves all member details to a text file with formatted columns.
    Creates a header row and writes each member's data in aligned columns.
    Handles both regular and premium member types with appropriate formatting.
     */
    private void saveToFile(){
        try(FileWriter writer=new FileWriter("MemberDetails.txt")){
            // Create formatted header row
            String header= String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-15s %-10s %-10s %-15s %-15s %-15s %-15s %-15s\n",
                    "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", 
                    "Plan", "Price", "Attendance", "Loyalty Points", "Active Status", 
                    "Full Payment", "Discount Amount", "Net Amount Paid");
            writer.write(header+"\n");

            // Write each member's data
            for(GymMember member : members){
                String plan="";
                double price=0;
                boolean fullPayment=false;
                double discountAmount=0;
                double netAmountPaid=0;

                // Handle member type-specific fields
                if(member instanceof RegularMember){
                    RegularMember rm=(RegularMember) member;
                    plan=rm.getPlan();
                    price=rm.getPrice();
                    fullPayment=true;
                    discountAmount=0;
                    netAmountPaid=price;
                }else if(member instanceof PremiumMember){
                    PremiumMember pm=(PremiumMember) member;
                    plan="Premium";
                    price=pm.getPremiumCharge();
                    fullPayment=pm.getIsFullPayment();
                    discountAmount=pm.getDiscountAmount();
                    netAmountPaid=pm.getPaidAmount();
                }
                // Format member data into aligned columns
                String line=String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-15s %-10.2f %-10d %-15.2f %-15b %-15b %-15.2f %-15.2f\n",
                        member.getId(),member.getName(),member.getLocation(),
                        member.getPhone(),member.getEmail(),member.getMembershipStartDate(),plan,price,
                        member.getAttendance(),member.getLoyaltyPoints(),member.getActiveStatus(),fullPayment,discountAmount,netAmountPaid);
                writer.write(line);
            }
            showMessage("Member details saved successfully to MemberDetails.txt");
        }catch(IOException e){
            showError("Error saving to file:"+e.getMessage());
        }
    }

    private void readFromFile() {
        JFrame displayFrame = new JFrame("Member Details from File");
        displayFrame.setLayout(new BorderLayout());

        // Column names matching the 14 attributes
        String[] columnNames = {
                "ID", "Name", "Location", "Phone", "Email", 
                "Membership Start Date", "Plan", "Price", 
                "Attendance", "Loyalty Points", "Active Status",
                "Full Payment", "Discount Amount", "Net Amount Paid"
            };
        // Configure table model and appearance
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Monospaced", Font.PLAIN, 12));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        JScrollPane scrollPane = new JScrollPane(table);

        try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
            String line;
            boolean isHeader = true;
            // Read file line by line
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) 
                    continue;

                if (!isHeader) { // Skip the header line since we have our own column names
                    String[] parts = line.split("\\s+", 14);
                    if (parts.length >= 14) {
                        // Add data to table model
                        model.addRow(new Object[]{
                                parts[0], parts[1], parts[2], parts[3], parts[4],
                                parts[5], parts[6], parts[7], parts[8], parts[9],
                                Boolean.parseBoolean(parts[10]), Boolean.parseBoolean(parts[11]),
                                Double.parseDouble(parts[12]), Double.parseDouble(parts[13])
                            });
                    }
                }
                isHeader = false;
            }

            // Set column widths to match the original format
            table.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
            table.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            table.getColumnModel().getColumn(2).setPreferredWidth(150);  // Location
            table.getColumnModel().getColumn(3).setPreferredWidth(150);  // Phone
            table.getColumnModel().getColumn(4).setPreferredWidth(250);  // Email
            table.getColumnModel().getColumn(5).setPreferredWidth(200);  // Membership Start Date
            table.getColumnModel().getColumn(6).setPreferredWidth(150);  // Plan
            table.getColumnModel().getColumn(7).setPreferredWidth(100);  // Price
            table.getColumnModel().getColumn(8).setPreferredWidth(100);  // Attendance
            table.getColumnModel().getColumn(9).setPreferredWidth(150);  // Loyalty Points
            table.getColumnModel().getColumn(10).setPreferredWidth(150); // Active Status
            table.getColumnModel().getColumn(11).setPreferredWidth(150); // Full Payment
            table.getColumnModel().getColumn(12).setPreferredWidth(150); // Discount Amount
            table.getColumnModel().getColumn(13).setPreferredWidth(150); // Net Amount Paid

        } catch (IOException e) {
            showError("Error reading from file: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            showError("Error parsing data: " + e.getMessage());
            return;
        }
        //Display the table
        displayFrame.add(scrollPane, BorderLayout.CENTER);
        displayFrame.setSize(1500, 600);
        displayFrame.setVisible(true);
    }

    private void showMessage(String message){
        JOptionPane.showMessageDialog(frame,message);
    }

    private void showError(String message){
        JOptionPane.showMessageDialog(frame,message,"Error",JOptionPane.ERROR_MESSAGE);
    }
    //main method
    public static void main(String[] args){
        new GymGUI();
    }
}