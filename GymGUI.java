import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GymGUI extends JFrame {
    private ArrayList<GymMember> members;
    private DefaultListModel<String> listModel;
    private JList<String> memberList;
    private JTextArea detailArea;
    private JButton markAttendanceBtn, upgradeBtn, payBtn, discountBtn, revertBtn;
    private JTextField upgradePlanField, payAmountField;
    private JButton addMemberBtn;

    public GymGUI() {
        members = new ArrayList<>();
        listModel = new DefaultListModel<>();
        setTitle("Gym Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // Create main panel with tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Add Member", createAddMemberPanel());
        tabbedPane.addTab("Manage Members", createManagePanel());
        add(tabbedPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createAddMemberPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Common fields
        JTextField idField = new JTextField(10);
        JTextField nameField = new JTextField(10);
        JTextField locationField = new JTextField(10);
        JTextField emailField = new JTextField(10);
        JTextField phoneField = new JTextField(10);
        JTextField genderField = new JTextField(10);
        JTextField dobField = new JTextField(10);
        JTextField startDateField = new JTextField(10);

        // Type-specific fields
        JTextField referralField = new JTextField(10);
        JTextField trainerField = new JTextField(10);
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Regular", "Premium"});

        // Labels and fields layout
        int row = 0;
        addLabelAndField(panel, gbc, "ID:", idField, row++);
        addLabelAndField(panel, gbc, "Name:", nameField, row++);
        addLabelAndField(panel, gbc, "Location:", locationField, row++);
        addLabelAndField(panel, gbc, "Email:", emailField, row++);
        addLabelAndField(panel, gbc, "Phone:", phoneField, row++);
        addLabelAndField(panel, gbc, "Gender:", genderField, row++);
        addLabelAndField(panel, gbc, "DOB (YYYY-MM-DD):", dobField, row++);
        addLabelAndField(panel, gbc, "Start Date (YYYY-MM-DD):", startDateField, row++);

        // Type selection
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Member Type:"), gbc);
        gbc.gridx = 1;
        panel.add(typeCombo, gbc);
        row++;

        // Referral (Regular) and Trainer (Premium)
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Referral Source (Regular):"), gbc);
        gbc.gridx = 1;
        panel.add(referralField, gbc);
        row++;

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Personal Trainer (Premium):"), gbc);
        gbc.gridx = 1;
        panel.add(trainerField, gbc);
        row++;

        // Add button
        addMemberBtn = new JButton("Add Member");
        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(addMemberBtn, gbc);

        addMemberBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText().trim());
                    String name = nameField.getText().trim();
                    String location = locationField.getText().trim();
                    String email = emailField.getText().trim();
                    String phone = phoneField.getText().trim();
                    String gender = genderField.getText().trim();
                    String dob = dobField.getText().trim();
                    String startDate = startDateField.getText().trim();

                    if (name.isEmpty() || location.isEmpty() || email.isEmpty() || phone.isEmpty() ||
                            gender.isEmpty() || dob.isEmpty() || startDate.isEmpty()) {
                        JOptionPane.showMessageDialog(panel, "All fields must be filled.");
                        return;
                    }

                    String type = (String) typeCombo.getSelectedItem();
                    if (type.equals("Regular")) {
                        String referral = referralField.getText().trim();
                        if (referral.isEmpty()) {
                            JOptionPane.showMessageDialog(panel, "Referral source is required for Regular member.");
                            return;
                        }
                        RegularMember rm = new RegularMember(id, name, location, email, phone, gender, dob, startDate, referral);
                        members.add(rm);
                        listModel.addElement(id + " - " + name + " (Regular)");
                    } else { // Premium
                        String trainer = trainerField.getText().trim();
                        if (trainer.isEmpty()) {
                            JOptionPane.showMessageDialog(panel, "Personal trainer is required for Premium member.");
                            return;
                        }
                        PremiumMember pm = new PremiumMember(id, name, location, email, phone, gender, dob, startDate, trainer);
                        members.add(pm);
                        listModel.addElement(id + " - " + name + " (Premium)");
                    }
                    JOptionPane.showMessageDialog(panel, "Member added successfully.");
                    clearFields(idField, nameField, locationField, emailField, phoneField,
                            genderField, dobField, startDateField, referralField, trainerField);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "ID must be a number.");
                }
            }
        });

        return panel;
    }

    private void addLabelAndField(JPanel panel, GridBagConstraints gbc, String label, JTextField field, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void clearFields(JTextField... fields) {
        for (JTextField f : fields) f.setText("");
    }

    private JPanel createManagePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Left: list of members
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder("Members"));
        memberList = new JList<>(listModel);
        memberList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(memberList);
        listPanel.add(listScroll, BorderLayout.CENTER);
        panel.add(listPanel, BorderLayout.WEST);

        // Right: details and actions
        JPanel rightPanel = new JPanel(new BorderLayout());
        detailArea = new JTextArea(15, 30);
        detailArea.setEditable(false);
        JScrollPane detailScroll = new JScrollPane(detailArea);
        rightPanel.add(detailScroll, BorderLayout.CENTER);

        // Action buttons panel
        JPanel actionPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        markAttendanceBtn = new JButton("Mark Attendance");
        upgradeBtn = new JButton("Upgrade Plan");
        payBtn = new JButton("Pay Due");
        discountBtn = new JButton("Calculate Discount");
        revertBtn = new JButton("Revert Member");
        JButton refreshBtn = new JButton("Refresh Details");

        upgradePlanField = new JTextField(10);
        payAmountField = new JTextField(10);

        actionPanel.add(new JLabel("Plan (Regular):"));
        actionPanel.add(upgradePlanField);
        actionPanel.add(new JLabel("Amount (Premium):"));
        actionPanel.add(payAmountField);
        actionPanel.add(markAttendanceBtn);
        actionPanel.add(upgradeBtn);
        actionPanel.add(payBtn);
        actionPanel.add(discountBtn);
        actionPanel.add(revertBtn);
        actionPanel.add(refreshBtn);

        rightPanel.add(actionPanel, BorderLayout.SOUTH);
        panel.add(rightPanel, BorderLayout.CENTER);

        // Listeners
        memberList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    displaySelectedMember();
                }
            }
        });

        markAttendanceBtn.addActionListener(e -> {
            GymMember member = getSelectedMember();
            if (member != null) {
                member.markAttendance();
                displaySelectedMember();
                JOptionPane.showMessageDialog(panel, "Attendance marked. Loyalty points updated.");
            }
        });

        upgradeBtn.addActionListener(e -> {
            GymMember member = getSelectedMember();
            if (member == null) return;
            if (!(member instanceof RegularMember)) {
                JOptionPane.showMessageDialog(panel, "Only Regular members can upgrade plan.");
                return;
            }
            RegularMember rm = (RegularMember) member;
            String plan = upgradePlanField.getText().trim();
            if (plan.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Enter a plan (Basic, Standard, Deluxe).");
                return;
            }
            String result = rm.upgradePlan(plan);
            JOptionPane.showMessageDialog(panel, result);
            displaySelectedMember();
        });

        payBtn.addActionListener(e -> {
            GymMember member = getSelectedMember();
            if (member == null) return;
            if (!(member instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(panel, "Only Premium members can pay due.");
                return;
            }
            PremiumMember pm = (PremiumMember) member;
            String amountStr = payAmountField.getText().trim();
            if (amountStr.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Enter amount to pay.");
                return;
            }
            try {
                double amount = Double.parseDouble(amountStr);
                String result = pm.payDueAmount(amount);
                JOptionPane.showMessageDialog(panel, result);
                displaySelectedMember();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Invalid amount.");
            }
        });

        discountBtn.addActionListener(e -> {
            GymMember member = getSelectedMember();
            if (member == null) return;
            if (!(member instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(panel, "Only Premium members can calculate discount.");
                return;
            }
            PremiumMember pm = (PremiumMember) member;
            pm.calculateDiscount();
            JOptionPane.showMessageDialog(panel, "Discount calculated. Check details.");
            displaySelectedMember();
        });

        revertBtn.addActionListener(e -> {
            GymMember member = getSelectedMember();
            if (member == null) return;
            String reason = JOptionPane.showInputDialog(panel, "Enter removal reason:");
            if (reason == null) return;
            if (member instanceof RegularMember) {
                ((RegularMember) member).revertRegularMember(reason);
            } else if (member instanceof PremiumMember) {
                ((PremiumMember) member).revertPremiumMember(reason);
            }
            // Remove from list if needed? The revert resets but does not remove from system.
            // We'll keep it but reset details.
            JOptionPane.showMessageDialog(panel, "Member reverted successfully.");
            displaySelectedMember();
        });

        refreshBtn.addActionListener(e -> displaySelectedMember());

        return panel;
    }

    private GymMember getSelectedMember() {
        int index = memberList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a member from the list.");
            return null;
        }
        return members.get(index);
    }

    private void displaySelectedMember() {
        GymMember member = getSelectedMember();
        if (member == null) {
            detailArea.setText("");
            return;
        }
        // Use display() method of each class, but we want text area, so we'll capture output via redirect?
        // Instead, we'll build a string manually using getters.
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(member.getId()).append("\n");
        sb.append("Name: ").append(member.getName()).append("\n");
        sb.append("Location: ").append(member.getLocation()).append("\n");
        sb.append("Phone: ").append(member.getPhoneNumber()).append("\n");
        sb.append("Email: ").append(member.getEmail()).append("\n");
        sb.append("Gender: ").append(member.getGender()).append("\n");
        sb.append("DOB: ").append(member.getDOB()).append("\n");
        sb.append("Start Date: ").append(member.getMembershipStartDate()).append("\n");
        sb.append("Attendance: ").append(member.getAttendance()).append("\n");
        sb.append("Loyalty Points: ").append(member.getLoyaltyPoints()).append("\n");
        sb.append("Active Status: ").append(member.getActiveStatus()).append("\n");

        if (member instanceof RegularMember) {
            RegularMember rm = (RegularMember) member;
            sb.append("Type: Regular\n");
            sb.append("Plan: ").append(rm.getPlan()).append("\n");
            sb.append("Price: ").append(rm.getPrice()).append("\n");
            sb.append("Attendance Limit: ").append(rm.getAttendanceLimit()).append("\n");
            sb.append("Eligible for Upgrade: ").append(rm.getIsEligibleForUpgrade()).append("\n");
            sb.append("Referral Source: ").append(rm.getReferralSource()).append("\n");
            sb.append("Removal Reason: ").append(rm.getRemovalReason()).append("\n");
        } else if (member instanceof PremiumMember) {
            PremiumMember pm = (PremiumMember) member;
            sb.append("Type: Premium\n");
            sb.append("Premium Charge: ").append(pm.getPremiumCharge()).append("\n");
            sb.append("Paid Amount: ").append(pm.getPaidAmount()).append("\n");
            sb.append("Remaining: ").append(pm.getPremiumCharge() - pm.getPaidAmount()).append("\n");
            sb.append("Full Payment: ").append(pm.getIsFullPayment()).append("\n");
            sb.append("Discount: ").append(pm.getDiscountAmount()).append("\n");
            sb.append("Personal Trainer: ").append(pm.getPersonalTrainer()).append("\n");
        }
        detailArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI());
    }
}