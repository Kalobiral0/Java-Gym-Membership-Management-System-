import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.*;
import java.util.ArrayList;

// Main class for the Gym Management System GUI
public class GymGUI {
    // ArrayList to store GymMember objects
    private ArrayList<GymMember> members = new ArrayList<>();
    // Main JFrame for the application
    private JFrame frame;

    // Text fields for member details input
    private JTextField idField, nameField, locationField, phoneField, emailField;
    private JTextField referralSourceField, paidAmountField, removalReasonField, trainerField;
    private JTextField regularPlanPriceField, premiumChargeField, discountField; 

    // JComboBoxes for date selection and plan selection
    private JComboBox<String> dobYearCombo, dobMonthCombo, dobDayCombo;
    private JComboBox<String> msYearCombo, msMonthCombo, msDayCombo;
    private JComboBox<String> planCombo;

    // Radio buttons for gender selection
    private JRadioButton maleRadio, femaleRadio;
    // ButtonGroup to ensure only one gender is selected
    private ButtonGroup genderGroup;

    // JTextArea to display member information and messages
    private JTextArea displayArea;

    // Constructor for GymGUI, initializes the GUI
    public GymGUI() {
        createGUI();
    }

    // Method to set up and display the GUI components
    private void createGUI() {
        // Initialize the main frame
        frame = new JFrame("Gym Management System - 24046509 SineMaharjan");
        frame.setSize(1000, 800); // Set frame size
        frame.setLayout(null); // Use absolute positioning
    
        // Labels for input fields
        JLabel idLabel =new JLabel("Member ID:");
        idLabel.setBounds(30, 20, 100, 25); 
        frame.add(idLabel);
        
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(300, 20, 60, 25); 
        frame.add(nameLabel);
        
        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setBounds(580, 20, 70, 25); 
        frame.add(locationLabel);
        
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(30, 60, 100, 25); 
        frame.add(phoneLabel);
        
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(300, 60, 60, 25); 
        frame.add(emailLabel);
        
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(580, 60, 70, 25); 
        frame.add(genderLabel);
        
        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(30, 100, 100, 25); 
        frame.add(dobLabel);
        
        JLabel msLabel = new JLabel("Membership Start:");
        msLabel.setBounds(330, 100, 130, 25); 
        frame.add(msLabel);
        
        JLabel referralLabel = new JLabel("Referral (Regular):");
        referralLabel.setBounds(680, 100, 120, 25); 
        frame.add(referralLabel);
        
        JLabel trainerLabel = new JLabel("Trainer (Premium):");
        trainerLabel.setBounds(680, 140, 120, 25); 
        frame.add(trainerLabel);
        
        JLabel planLabel = new JLabel("Plan (Regular):");
        planLabel.setBounds(30, 140, 100, 25); 
        frame.add(planLabel);
        
        JLabel regularPriceLabel = new JLabel("Plan Price (Regular):");
        regularPriceLabel.setBounds(300, 140, 130, 25); 
        frame.add(regularPriceLabel);
        
        JLabel premiumLabel = new JLabel("Charge (Premium):");
        premiumLabel.setBounds(30, 180, 120, 25); 
        frame.add(premiumLabel);
        
        JLabel paidLabel = new JLabel("Pay Amount (Prem):");
        paidLabel.setBounds(330, 180, 150, 25); 
        frame.add(paidLabel);

        JLabel discountLabel = new JLabel("Discount (Premium):");
        discountLabel.setBounds(680, 180, 120, 25); 
        frame.add(discountLabel);
        
        JLabel removalLabel = new JLabel("Removal Reason:");
        removalLabel.setBounds(300, 220, 120, 25); 
        frame.add(removalLabel);


        // Text Fields for data input
        idField = new JTextField();
        idField.setBounds(110, 20, 150, 25); 
        frame.add(idField);
        
        nameField = new JTextField();
        nameField.setBounds(370, 20, 150, 25); 
        frame.add(nameField);
        
        locationField = new JTextField();
        locationField.setBounds(660, 20, 150, 25); 
        frame.add(locationField);
        
        phoneField = new JTextField();
        phoneField.setBounds(110, 60, 150, 25); 
        frame.add(phoneField);
        
        emailField = new JTextField();
        emailField.setBounds(370, 60, 150, 25); 
        frame.add(emailField);
        
        // Radio buttons for gender selection
        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(660, 60, 70, 25); 
        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(730, 60, 80, 25); 
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true); // Default selection
        frame.add(maleRadio);
        frame.add(femaleRadio);
        
        // ComboBoxes for Date of Birth selection
        String[] years = new String[100];
        for (int i = 0; i < 100; i++) { years[i] = String.valueOf(2025 - i); }
        dobYearCombo = new JComboBox<>(years);
        dobYearCombo.setBounds(130, 100, 60, 25); 
        frame.add(dobYearCombo);
        String[] months = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        dobMonthCombo = new JComboBox<>(months);
        dobMonthCombo.setBounds(200, 100, 50, 25); 
        frame.add(dobMonthCombo);
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) { days[i] = String.format("%02d", i + 1); }
        dobDayCombo = new JComboBox<>(days);
        dobDayCombo.setBounds(260, 100, 50, 25); 
        frame.add(dobDayCombo);
        
        // ComboBoxes for Membership Start Date selection
        msYearCombo = new JComboBox<>(years); // Reusing the years array
        msYearCombo.setBounds(470, 100, 60, 25); 
        frame.add(msYearCombo);
        msMonthCombo = new JComboBox<>(months); // Reusing the months array
        msMonthCombo.setBounds(540, 100, 50, 25); 
        frame.add(msMonthCombo);
        msDayCombo = new JComboBox<>(days); // Reusing the days array
        msDayCombo.setBounds(600, 100, 50, 25); 
        frame.add(msDayCombo);
        
        referralSourceField = new JTextField();
        referralSourceField.setBounds(810, 100, 150, 25); 
        frame.add(referralSourceField);
        
        trainerField = new JTextField();
        trainerField.setBounds(810, 140, 150, 25); 
        frame.add(trainerField);

        // ComboBox for selecting regular member plan
        String[] plans = {"Basic", "Standard", "Deluxe"};
        planCombo = new JComboBox<>(plans);
        planCombo.setBounds(130, 140, 150, 25); 
        frame.add(planCombo);
        
        // Text field for regular plan price (auto-updated based on plan selection)
        regularPlanPriceField = new JTextField("6500.0"); // Default price for "Basic"
        regularPlanPriceField.setEditable(false); // Price is not directly editable
        regularPlanPriceField.setBounds(440, 140, 150, 25); 
        frame.add(regularPlanPriceField);

        // ItemListener to update regular plan price when plan selection changes
        planCombo.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selectedPlan = (String) planCombo.getSelectedItem();
                    double price = 0;
                    switch (selectedPlan.toLowerCase()) {
                        case "basic": price = 6500; break;
                        case "standard": price = 12500; break;
                        case "deluxe": price = 18500; break;
                        default: price = 0; 
                    }
                    regularPlanPriceField.setText(String.valueOf(price));
                }
            }
        });
        
        // Text field for premium charge (fixed value)
        premiumChargeField = new JTextField("50000.0");
        premiumChargeField.setEditable(false); // Premium charge is fixed
        premiumChargeField.setBounds(160, 180, 150, 25); 
        frame.add(premiumChargeField);

        // Text field for paid amount (for premium members)
        paidAmountField = new JTextField(); 
        paidAmountField.setBounds(490, 180, 150, 25); 
        frame.add(paidAmountField);
        
        // Text field for discount (for premium members, auto-calculated)
        discountField = new JTextField("0.0");
        discountField.setEditable(false); // Discount is calculated, not entered
        discountField.setBounds(810, 180, 150, 25); 
        frame.add(discountField);

        // Text field for removal reason
        removalReasonField = new JTextField();
        removalReasonField.setBounds(430, 220, 150, 25); 
        frame.add(removalReasonField);
        
        // Buttons for various actions
        JButton addRegularBtn = new JButton("Add Regular Member");
        addRegularBtn.setBounds(100, 270, 220, 30); 
        addRegularBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { addRegularMember(); }
        });
        frame.add(addRegularBtn);
        
        JButton addPremiumBtn = new JButton("Add Premium Member");
        addPremiumBtn.setBounds(330, 270, 220, 30); 
        addPremiumBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { addPremiumMember(); }
        });
        frame.add(addPremiumBtn);
        
        JButton activateBtn = new JButton("Activate Membership");
        activateBtn.setBounds(560, 270, 220, 30); 
        activateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { activateMembership(); }
        });
        frame.add(activateBtn);
        
        JButton deactivateBtn = new JButton("Deactivate Membership");
        deactivateBtn.setBounds(100, 310, 220, 30); 
        deactivateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { deactivateMembership(); }
        });
        frame.add(deactivateBtn);

        JButton markAttendanceBtn = new JButton("Mark Attendance");
        markAttendanceBtn.setBounds(330, 310, 220, 30); 
        markAttendanceBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { markAttendance(); }
        });
        frame.add(markAttendanceBtn);

        JButton upgradePlanBtn = new JButton("Upgrade Plan (Regular)");
        upgradePlanBtn.setBounds(560, 310, 220, 30); 
        upgradePlanBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { upgradeRegularMemberPlan(); }
        });
        frame.add(upgradePlanBtn);

        JButton revertRegularBtn = new JButton("Revert Regular Member");
        revertRegularBtn.setBounds(100, 350, 220, 30); 
        revertRegularBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { revertRegularMember(); }
        });
        frame.add(revertRegularBtn);
        
        JButton revertPremiumBtn = new JButton("Revert Premium Member");
        revertPremiumBtn.setBounds(330, 350, 220, 30); 
        revertPremiumBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { revertPremiumMember(); }
        });
        frame.add(revertPremiumBtn);

        JButton payDueAmountBtn = new JButton("Pay Due (Premium)");
        payDueAmountBtn.setBounds(560, 350, 220, 30); 
        payDueAmountBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { payDueAmountForPremium(); }
        });
        frame.add(payDueAmountBtn);

        JButton calculateDiscountBtn = new JButton("Calc. Discount (Prem)"); 
        calculateDiscountBtn.setBounds(100, 390, 220, 30); 
        calculateDiscountBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { calculatePremiumDiscount(); }
        });
        frame.add(calculateDiscountBtn);

        JButton saveToFileBtn = new JButton("Save Members to File");
        saveToFileBtn.setBounds(330, 390, 220, 30); 
        saveToFileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { saveMembersToFile(); }
        });
        frame.add(saveToFileBtn);

        JButton readFromFileBtn = new JButton("Read Members from File");
        readFromFileBtn.setBounds(560, 390, 220, 30); 
        readFromFileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { readMembersFromFile(); }
        });
        frame.add(readFromFileBtn);
        
        JButton displayBtn = new JButton("Display All Members");
        displayBtn.setBounds(100, 430, 680, 30); 
        displayBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { displayMembers(); }
        });
        frame.add(displayBtn);

        JButton clearBtn = new JButton("Clear Fields");
        clearBtn.setBounds(100, 470, 680, 30); 
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { clearFields(); }
        });
        frame.add(clearBtn);
        
        // JTextArea for displaying output, wrapped in a JScrollPane
        displayArea = new JTextArea();
        displayArea.setEditable(false); // User cannot edit the display area
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(30, 520, 940, 250); 
        frame.add(scrollPane);
        
        // Make the frame visible
        frame.setVisible(true);
    }

    // Helper method to find a member by their ID
    private GymMember findMemberById(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return member; // Return member if found
            }
        }
        return null; // Return null if member not found
    }

    // Action listener method to add a regular member
    private void addRegularMember() {
        try {
            // Validate essential input fields
            if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty() ||
                locationField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty() ||
                emailField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "ID, Name, Location, Phone, and Email are required.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!maleRadio.isSelected() && !femaleRadio.isSelected()) {
                 JOptionPane.showMessageDialog(frame, "Please select a gender.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());
            // Check if member ID already exists
            if (findMemberById(id) != null) {
                JOptionPane.showMessageDialog(frame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get member details from input fields
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleRadio.isSelected() ? "Male" : "Female";
            String dob = dobYearCombo.getSelectedItem() + "-" + dobMonthCombo.getSelectedItem() + "-" + dobDayCombo.getSelectedItem();
            String msDate = msYearCombo.getSelectedItem() + "-" + msMonthCombo.getSelectedItem() + "-" + msDayCombo.getSelectedItem();
            String referralSource = referralSourceField.getText().trim();
            
            // Create and add new RegularMember
            RegularMember member = new RegularMember(id, name, location, phone, email, gender, dob, msDate, referralSource);
            String selectedPlan = (String) planCombo.getSelectedItem();
            member.upgradePlan(selectedPlan); // Set the initial plan and price

            members.add(member);
            JOptionPane.showMessageDialog(frame, "Regular member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields(); // Clear input fields after adding
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error adding regular member: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to add a premium member
    private void addPremiumMember() {
        try {
             // Validate essential input fields
            if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty() ||
                locationField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty() ||
                emailField.getText().trim().isEmpty() || trainerField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "ID, Name, Location, Phone, Email, and Trainer Name are required.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
             if (!maleRadio.isSelected() && !femaleRadio.isSelected()) {
                 JOptionPane.showMessageDialog(frame, "Please select a gender.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());
            // Check if member ID already exists
            if (findMemberById(id) != null) {
                JOptionPane.showMessageDialog(frame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get member details from input fields
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleRadio.isSelected() ? "Male" : "Female";
            String dob = dobYearCombo.getSelectedItem() + "-" + dobMonthCombo.getSelectedItem() + "-" + dobDayCombo.getSelectedItem();
            String msDate = msYearCombo.getSelectedItem() + "-" + msMonthCombo.getSelectedItem() + "-" + msDayCombo.getSelectedItem();
            String trainer = trainerField.getText().trim();
            
            // Create and add new PremiumMember
            PremiumMember member = new PremiumMember(id, name, location, phone, email, gender, dob, msDate, trainer);
            members.add(member);
            JOptionPane.showMessageDialog(frame, "Premium member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields(); // Clear input fields after adding
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error adding premium member: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to activate a member's membership
    private void activateMembership() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
            if (member != null) {
                if (member.isActiveStatus()) { // Check if already active
                    JOptionPane.showMessageDialog(frame, "Membership for ID: " + id + " is already active.", "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    member.activateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership activated for ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to deactivate a member's membership
    private void deactivateMembership() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
            if (member != null) {
                if (!member.isActiveStatus()) { // Check if already inactive
                     JOptionPane.showMessageDialog(frame, "Membership for ID: " + id + " is already inactive.", "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership deactivated for ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to mark attendance for a member
    private void markAttendance() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
            if (member != null) {
                if (member.isActiveStatus()) { // Attendance can only be marked for active members
                    member.markAttendance();
                    JOptionPane.showMessageDialog(frame, "Attendance marked for ID: " + id + ". New attendance: " + member.getAttendance(), "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Cannot mark attendance - membership is inactive for ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to upgrade a regular member's plan
    private void upgradeRegularMemberPlan() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID to upgrade.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            GymMember gymMember = findMemberById(id);

            if (gymMember != null && gymMember instanceof RegularMember) {
                RegularMember member = (RegularMember) gymMember;
                if (!member.isActiveStatus()) { // Plan can only be upgraded for active members
                    JOptionPane.showMessageDialog(frame, "Member ID: " + id + " is inactive. Activate first to upgrade plan.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String newPlan = (String) planCombo.getSelectedItem(); // Get new plan from ComboBox
                String result = member.upgradePlan(newPlan); // Attempt to upgrade
                JOptionPane.showMessageDialog(frame, result, "Plan Upgrade", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Regular Member ID not found or member is not a Regular type!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Action listener method to revert (remove) a regular member
    private void revertRegularMember() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID to revert.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (removalReasonField.getText().trim().isEmpty()) { // Removal reason is required
                JOptionPane.showMessageDialog(frame, "Please enter a removal reason.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            String removalReason = removalReasonField.getText().trim();
            GymMember member = findMemberById(id);

            if (member != null && member instanceof RegularMember) {
                ((RegularMember)member).revertRegularMember(removalReason);
                JOptionPane.showMessageDialog(frame, "Regular member reverted for ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Regular Member ID not found or member is not a Regular type!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to revert (remove) a premium member
    private void revertPremiumMember() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID to revert.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
             GymMember member = findMemberById(id);

            if (member != null && member instanceof PremiumMember) {
                ((PremiumMember)member).revertPremiumMember(); 
                JOptionPane.showMessageDialog(frame, "Premium member reverted for ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member ID not found or member is not a Premium type!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to pay due amount for a premium member
    private void payDueAmountForPremium() {
        try {
            if (idField.getText().trim().isEmpty() || paidAmountField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID and Amount to Pay.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            double amountToPay = Double.parseDouble(paidAmountField.getText().trim());

            if (amountToPay <= 0) { // Payment amount must be positive
                 JOptionPane.showMessageDialog(frame, "Payment amount must be positive.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            GymMember gymMember = findMemberById(id);
            if (gymMember != null && gymMember instanceof PremiumMember) {
                PremiumMember member = (PremiumMember) gymMember;
                String result = member.payDueAmount(amountToPay); // Process payment
                JOptionPane.showMessageDialog(frame, result, "Payment Status", JOptionPane.INFORMATION_MESSAGE);
                // If payment results in full payment, automatically calculate discount
                if (member.isFullPayment()) {
                    member.calculateDiscount(); 
                    discountField.setText(String.valueOf(member.getDiscountAmount())); // Update discount field
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member ID not found or member is not a Premium type!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID or Amount format! Please enter numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to calculate discount for a premium member
    private void calculatePremiumDiscount() {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter Member ID to calculate discount.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idField.getText().trim());
            GymMember gymMember = findMemberById(id);

            if (gymMember != null && gymMember instanceof PremiumMember) {
                PremiumMember member = (PremiumMember) gymMember;
                member.calculateDiscount(); // Calculate discount
                discountField.setText(String.valueOf(member.getDiscountAmount())); // Update discount field in GUI
                 if (member.isFullPayment()) {
                    JOptionPane.showMessageDialog(frame, "Discount calculated for ID: " + id + ". Discount: " + member.getDiscountAmount(), "Discount Calculation", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "No discount applicable for ID: " + id + " as full payment is not made.", "Discount Calculation", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member ID not found or member is not a Premium type!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to display all members in the display area
    private void displayMembers() {
        StringBuilder displayTextBuilder = new StringBuilder(); // Use StringBuilder for efficiency
        if (members.isEmpty()) {
            displayTextBuilder.append("No members in the system.\n");
        } else {
            displayTextBuilder.append("===== ALL MEMBERS =====\n\n");
            for (GymMember member : members) {
                displayTextBuilder.append("=== ").append(member.getMemberType()).append(" ===\n");
                displayTextBuilder.append("ID: ").append(member.getId()).append("\n");
                displayTextBuilder.append("Name: ").append(member.getName()).append("\n");
                displayTextBuilder.append("Location: ").append(member.getLocation()).append("\n");
                displayTextBuilder.append("Phone: ").append(member.getPhone()).append("\n");
                displayTextBuilder.append("Email: ").append(member.getEmail()).append("\n");
                displayTextBuilder.append("Gender: ").append(member.getGender()).append("\n");
                displayTextBuilder.append("DOB: ").append(member.getDOB()).append("\n");
                displayTextBuilder.append("Membership Start: ").append(member.getMembershipStartDate()).append("\n");
                displayTextBuilder.append("Attendance: ").append(member.getAttendance()).append("\n");
                displayTextBuilder.append("Loyalty Points: ").append(member.getLoyaltyPoints()).append("\n");
                displayTextBuilder.append("Status: ").append(member.isActiveStatus() ? "Active" : "Inactive").append("\n");
                displayTextBuilder.append(member.getSpecificDetails()); // Append specific details for Regular/Premium
                displayTextBuilder.append("\n-------------------------------------\n");
            }
        }
        displayArea.setText(displayTextBuilder.toString()); // Set the text to the JTextArea
    }
   
    // Action listener method to clear all input fields
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        genderGroup.clearSelection(); // Clear radio button selection
        maleRadio.setSelected(true);  // Reset to default gender
        dobYearCombo.setSelectedIndex(0);
        dobMonthCombo.setSelectedIndex(0);
        dobDayCombo.setSelectedIndex(0);
        msYearCombo.setSelectedIndex(0);
        msMonthCombo.setSelectedIndex(0);
        msDayCombo.setSelectedIndex(0);
        referralSourceField.setText("");
        trainerField.setText("");
        planCombo.setSelectedIndex(0); // This will also reset regularPlanPriceField via its listener
        paidAmountField.setText("");
        removalReasonField.setText("");
        discountField.setText("0.0"); // Reset non-editable discount field
        displayArea.setText("");      // Clear the display area
    }

    // Action listener method to save member details to a file
    private void saveMembersToFile() {
        // Define the header for the file
        String header = String.format("%-5s %-20s %-15s %-15s %-25s %-15s %-12s %-10s %-10s %-10s %-10s %-15s %-10s %-15s %-15s\n",
                "ID", "Name", "Location", "Phone", "Email", "Memb. Start", "DOB", "Gender", "Plan/Type", "Price/Chg",
                "Attendance", "Loyalty", "Active", "FullPay(P)", "Discount(P)");

        try (PrintWriter writer = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
            writer.println("===== Gym Member Details =====");
            writer.print(header);
            writer.println(new String(new char[180]).replace("\0", "-")); // Separator line

            // Iterate through members and write their details
            for (GymMember member : members) {
                String planOrType = "N/A";
                String priceOrCharge = "N/A";
                String fullPaymentStatus = "N/A"; // Specific to PremiumMember
                String discountVal = "N/A";       // Specific to PremiumMember

                if (member instanceof RegularMember) {
                    RegularMember rm = (RegularMember) member;
                    planOrType = rm.getPlan();
                    priceOrCharge = String.valueOf(rm.getPrice());
                } else if (member instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) member;
                    planOrType = "Premium"; 
                    priceOrCharge = String.valueOf(pm.getPremiumCharge());
                    fullPaymentStatus = pm.isFullPayment() ? "Yes" : "No";
                    discountVal = String.valueOf(pm.getDiscountAmount());
                }

                // Write formatted member data
                writer.printf("%-5d %-20s %-15s %-15s %-25s %-15s %-12s %-10s %-10s %-10s %-10d %-15.1f %-10s %-15s %-15s\n",
                        member.getId(),
                        member.getName(),
                        member.getLocation(),
                        member.getPhone(),
                        member.getEmail(),
                        member.getMembershipStartDate(),
                        member.getDOB(),
                        member.getGender(),
                        planOrType,
                        priceOrCharge,
                        member.getAttendance(),
                        member.getLoyaltyPoints(),
                        member.isActiveStatus() ? "Active" : "Inactive",
                        fullPaymentStatus,
                        discountVal);
            }
            JOptionPane.showMessageDialog(frame, "Member details saved to MemberDetails.txt", "File Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving to file: " + e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener method to read member details from a file and display them
    private void readMembersFromFile() {
        File file = new File("MemberDetails.txt");
        if (!file.exists()) { // Check if file exists
            JOptionPane.showMessageDialog(frame, "MemberDetails.txt not found.", "File Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        StringBuilder fileContent = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            // Read file line by line
            while ((line = reader.readLine()) != null) {
                fileContent.append(line).append("\n");
            }
            displayArea.setText(fileContent.toString()); // Display content in JTextArea
            displayArea.setCaretPosition(0); // Scroll to the top
            JOptionPane.showMessageDialog(frame, "Member details read from MemberDetails.txt and displayed.", "File Read", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error reading from file: " + e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
           
        }
    }

    // Main method to launch the application
    public static void main(String[] args) {
       
        new GymGUI(); 
    }
}