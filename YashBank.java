import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class YashBank extends JFrame {
    CardLayout card = new CardLayout();
    JPanel mainPanel = new JPanel(card);

    // Data
    HashMap<String, String> users = new HashMap<>(); // acc -> pin
    HashMap<String, String> names = new HashMap<>(); // acc -> name
    HashMap<String, Double> balances = new HashMap<>();
    ArrayList<String> history = new ArrayList<>();
    String currentAcc = "";

    // Fields
    JTextField regName, regAcc, regAmt;
    JPasswordField regPin;
    JTextField loginAcc;
    JPasswordField loginPin;
    JTextField amtField;
    JLabel dashName, dashAcc, dashBal, welcomeLabel;

    public YashBank() {
        setTitle("YASH BANK - App");
        setSize(420, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // --- SPLASH SCREEN ---
        JPanel splash = new JPanel(null);
        splash.setBackground(new Color(0, 45, 120));
        JLabel logo = new JLabel("YASH", SwingConstants.CENTER);
        logo.setBounds(60, 180, 300, 70);
        logo.setFont(new Font("Arial", Font.BOLD, 55));
        logo.setForeground(Color.WHITE);
        splash.add(logo);
        JLabel bank = new JLabel("BANK", SwingConstants.CENTER);
        bank.setBounds(60, 250, 300, 40);
        bank.setFont(new Font("Arial", Font.BOLD, 35));
        bank.setForeground(new Color(255, 200, 0));
        splash.add(bank);
        JLabel load = new JLabel("Loading your secure banking...", SwingConstants.CENTER);
        load.setBounds(60, 320, 300, 30);
        load.setForeground(Color.WHITE);
        splash.add(load);

        // --- WELCOME SCREEN ---
        JPanel welcome = new JPanel(null);
        welcome.setBackground(Color.WHITE);
        JLabel w1 = new JLabel("Welcome to", SwingConstants.CENTER);
        w1.setBounds(20, 80, 360, 30);
        w1.setFont(new Font("Arial", Font.PLAIN, 20));
        welcome.add(w1);
        JLabel w2 = new JLabel("YASH BANK", SwingConstants.CENTER);
        w2.setBounds(20, 110, 360, 50);
        w2.setFont(new Font("Arial", Font.BOLD, 36));
        w2.setForeground(new Color(0, 45, 120));
        welcome.add(w2);
        JLabel w3 = new JLabel("Banking Made Simple & Safe", SwingConstants.CENTER);
        w3.setBounds(20, 165, 360, 30);
        w3.setForeground(Color.GRAY);
        welcome.add(w3);

        JButton btnCreate = styleBtn("CREATE NEW ACCOUNT", new Color(0, 150, 80));
        btnCreate.setBounds(40, 260, 320, 50);
        welcome.add(btnCreate);
        JButton btnLogin = styleBtn("LOGIN TO ACCOUNT", new Color(0, 45, 120));
        btnLogin.setBounds(40, 330, 320, 50);
        welcome.add(btnLogin);
        JLabel w4 = new JLabel("Demo App for College Project", SwingConstants.CENTER);
        w4.setBounds(20, 450, 360, 30);
        w4.setForeground(Color.GRAY);
        welcome.add(w4);

        // --- REGISTER SCREEN ---
        JPanel register = createFormPanel("Create Account");
        regName = addField(register, "Full Name:", 130);
        regAcc = addField(register, "Account No:", 180);
        regPin = new JPasswordField();
        regPin.setBounds(140, 230, 220, 35);
        register.add(regPin);
        JLabel pinL = new JLabel("PIN (4 digit):");
        pinL.setBounds(20, 230, 120, 30);
        register.add(pinL);
        regAmt = addField(register, "First Deposit:", 280);
        JButton regBtn = styleBtn("CREATE ACCOUNT", new Color(0, 150, 80));
        regBtn.setBounds(40, 350, 320, 50);
        register.add(regBtn);
        JButton back1 = styleBtn("BACK", Color.GRAY);
        back1.setBounds(40, 410, 320, 40);
        register.add(back1);

        // --- LOGIN SCREEN ---
        JPanel login = createFormPanel("Login");
        loginAcc = addField(login, "Account No:", 130);
        loginPin = new JPasswordField();
        loginPin.setBounds(140, 180, 220, 35);
        login.add(loginPin);
        JLabel lpin = new JLabel("PIN:");
        lpin.setBounds(20, 180, 120, 30);
        login.add(lpin);
        JButton loginBtn = styleBtn("LOGIN", new Color(0, 45, 120));
        loginBtn.setBounds(40, 260, 320, 50);
        login.add(loginBtn);
        JButton back2 = styleBtn("BACK", Color.GRAY);
        back2.setBounds(40, 320, 320, 40);
        login.add(back2);

        // --- DASHBOARD SCREEN ---
        JPanel dash = new JPanel(null);
        dash.setBackground(new Color(245, 247, 255));
        JPanel top = new JPanel(null);
        top.setBounds(0, 0, 420, 160);
        top.setBackground(new Color(0, 45, 120));
        dash.add(top);
        welcomeLabel = new JLabel("Hello, User", SwingConstants.LEFT);
        welcomeLabel.setBounds(20, 15, 360, 30);
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        top.add(welcomeLabel);
        dashName = new JLabel("Account: 1234");
        dashName.setBounds(20, 50, 360, 25);
        dashName.setForeground(Color.WHITE);
        top.add(dashName);
        dashBal = new JLabel("Balance: Rs. 0");
        dashBal.setBounds(20, 80, 360, 35);
        dashBal.setForeground(new Color(255, 200, 0));
        dashBal.setFont(new Font("Arial", Font.BOLD, 22));
        top.add(dashBal);

        dashAcc = new JLabel("");
        dashAcc.setBounds(0, 0, 0, 0);
        dash.add(dashAcc);

        amtField = new JTextField();
        amtField.setBounds(30, 180, 340, 45);
        amtField.setFont(new Font("Arial", Font.PLAIN, 18));
        amtField.setBorder(BorderFactory.createTitledBorder("Enter Amount"));
        dash.add(amtField);

        JButton depBtn = styleBtn("DEPOSIT", new Color(0, 150, 80));
        depBtn.setBounds(30, 245, 165, 50);
        dash.add(depBtn);
        JButton withBtn = styleBtn("WITHDRAW", new Color(220, 80, 0));
        withBtn.setBounds(205, 245, 165, 50);
        dash.add(withBtn);
        JButton balBtn = styleBtn("CHECK BALANCE", new Color(100, 0, 150));
        balBtn.setBounds(30, 310, 165, 50);
        dash.add(balBtn);
        JButton stmtBtn = styleBtn("MINI STATEMENT", new Color(0, 120, 180));
        stmtBtn.setBounds(205, 310, 165, 50);
        dash.add(stmtBtn);
        JButton logoutBtn = styleBtn("LOGOUT", Color.RED);
        logoutBtn.setBounds(30, 380, 340, 45);
        dash.add(logoutBtn);
        JLabel demo = new JLabel("YASH BANK - Your Money is Safe", SwingConstants.CENTER);
        demo.setBounds(20, 450, 360, 30);
        demo.setForeground(Color.GRAY);
        dash.add(demo);

        mainPanel.add(splash, "splash");
        mainPanel.add(welcome, "welcome");
        mainPanel.add(register, "register");
        mainPanel.add(login, "login");
        mainPanel.add(dash, "dash");
        add(mainPanel);
        card.show(mainPanel, "splash");

        // Timer for splash -> welcome
        Timer t = new Timer(2000, e -> card.show(mainPanel, "welcome"));
        t.setRepeats(false);
        t.start();

        btnCreate.addActionListener(e -> card.show(mainPanel, "register"));
        btnLogin.addActionListener(e -> card.show(mainPanel, "login"));
        back1.addActionListener(e -> card.show(mainPanel, "welcome"));
        back2.addActionListener(e -> card.show(mainPanel, "welcome"));

        regBtn.addActionListener(e -> {
            String name = regName.getText().trim();
            String acc = regAcc.getText().trim();
            String pin = new String(regPin.getPassword()).trim();
            String amtS = regAmt.getText().trim();
            if (name.isEmpty() || acc.isEmpty() || pin.isEmpty() || amtS.isEmpty()) {
                showMsg("Please Fill All Fields!");
                return;
            }
            if (users.containsKey(acc)) {
                showMsg("Account Already Exists!");
                return;
            }
            try {
                double amt = Double.parseDouble(amtS);
                users.put(acc, pin);
                names.put(acc, name);
                balances.put(acc, amt);
                history.add("Account " + acc + " Created with Rs. " + amt);
                showMsg("Account Created!\nNow Login with Acc: " + acc);
                regName.setText("");
                regAcc.setText("");
                regPin.setText("");
                regAmt.setText("");
                card.show(mainPanel, "login");
            } catch (Exception ex) {
                showMsg("Enter Amount as Number!");
            }
        });

        loginBtn.addActionListener(e -> {
            String acc = loginAcc.getText().trim();
            String pin = new String(loginPin.getPassword()).trim();
            if (users.containsKey(acc) && users.get(acc).equals(pin)) {
                currentAcc = acc;
                welcomeLabel.setText("Hello, " + names.get(acc));
                dashName.setText("Account No: " + acc + "  |  Name: " + names.get(acc));
                updateBalance();
                loginAcc.setText("");
                loginPin.setText("");
                card.show(mainPanel, "dash");
            } else {
                showMsg("Wrong Account No or PIN!\nFirst Create Account");
            }
        });

        depBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(amtField.getText().trim());
                if (amt <= 0) {
                    showMsg("Enter Valid Amount!");
                    return;
                }
                balances.put(currentAcc, balances.get(currentAcc) + amt);
                history.add("Deposited Rs. " + amt + " to " + currentAcc);
                updateBalance();
                amtField.setText("");
                showMsg("Deposited Rs. " + amt + " Successfully!");
            } catch (Exception ex) {
                showMsg("Enter Amount First!");
            }
        });

        withBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(amtField.getText().trim());
                double bal = balances.get(currentAcc);
                if (amt > bal) {
                    showMsg("Not Enough Balance!");
                    return;
                }
                balances.put(currentAcc, bal - amt);
                history.add("Withdrawn Rs. " + amt + " from " + currentAcc);
                updateBalance();
                amtField.setText("");
                showMsg("Withdrawn Rs. " + amt + " Successfully!");
            } catch (Exception ex) {
                showMsg("Enter Amount First!");
            }
        });

        balBtn.addActionListener(e -> updateBalance());
        stmtBtn.addActionListener(e -> {
            String msg = "MINI STATEMENT\n\n";
            for (String h : history)
                msg += h + "\n";
            if (history.isEmpty())
                msg += "No Transactions Yet";
            showMsg(msg);
        });
        logoutBtn.addActionListener(e -> card.show(mainPanel, "welcome"));

        setVisible(true);
    }

    void updateBalance() {
        dashBal.setText("Balance: Rs. " + balances.get(currentAcc));
    }

    void showMsg(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

    JButton styleBtn(String txt, Color c) {
        JButton b = new JButton(txt);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setFocusPainted(false);
        return b;
    }

    JPanel createFormPanel(String title) {
        JPanel p = new JPanel(null);
        p.setBackground(Color.WHITE);
        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setBounds(20, 30, 360, 40);
        t.setFont(new Font("Arial", Font.BOLD, 26));
        t.setForeground(new Color(0, 45, 120));
        p.add(t);
        return p;
    }

    JTextField addField(JPanel p, String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(20, y, 120, 30);
        p.add(l);
        JTextField f = new JTextField();
        f.setBounds(140, y, 220, 35);
        p.add(f);
        return f;
    }

    public static void main(String[] args) {
        new YashBank();
    }
}