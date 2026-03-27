////////////////////////////////////////////////////
//Contact Management Application using java Swing
//                                               
//                                               
//      C:/Swing101/CmManager                                        
// javac *.java
// java -cp ".;C:/Swing101/CmManager/sqlite-jdbc-3.50.2.0.jar" ContactManagementApplication

import javax.swing.*;
import java.awt.*;
import java.awt.Color;

public class ContactManagementApplication extends JFrame{

 	private String drivername = "org.sqlite.JDBC";     
	private String connstr = "jdbc:sqlite:C:\\Swing101\\CmManager\\ContactManagementApp.db"; 

	public ContactManagementApplication(){

		setTitle("Contact Management System");
		setSize(600,700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		try {
            		ImageIcon img = new ImageIcon("C:\\Swing101\\CmManager\\Logo\\MainLogo.jpeg");
            		setIconImage(img.getImage());
        	} catch (Exception e) {
            		System.out.println("Logo file not found.");
        	}

		// Declaration of JPanel
		JTabbedPane tabbedPane = new JTabbedPane();

		// ContactGroups tab
		ContactGroups grpModule = new ContactGroups( drivername, connstr);
		tabbedPane.addTab("Groups",grpModule.getContentPane());

		// Contacts tab
		Contacts contactModule = new Contacts(drivername, connstr);
		tabbedPane.addTab("Contacts",contactModule.getContentPane());


		// About tab
		JPanel aboutPanel = new JPanel();
		aboutPanel.setLayout(new BoxLayout(aboutPanel,BoxLayout.Y_AXIS));
		aboutPanel.setBackground(Color.WHITE);

		// Logo
		JLabel logoLabel = new JLabel();
		try{
			ImageIcon rawIcon = new ImageIcon("C:\\Swing101\\CmManager\\Logo\\MainLogo.jpeg");
			if(rawIcon.getIconWidth() > 0){
				Image scaledImage = rawIcon.getImage().getScaledInstance(150,150,Image.SCALE_SMOOTH);
				logoLabel.setIcon(new ImageIcon(scaledImage));
			}else{
				logoLabel.setText("[Logo file not found]");
			}
		} catch (Exception e){
			logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		}

		JLabel lblAbout = new JLabel("<html><center>"
    		+ "<h1 style='text-align: center;'>Contact Management System</h1>"
    		+ "<p style='font-size: 14px; text-align: center;'>Developed by</p>"
    		+ "<h2 style='color: blue; text-align: center;'>Sidharth P Pai</h2>"
    		+ "<br><p>Built with Java Swing & SQLite</p>"
    		+ "</center></html>");
    
		lblAbout.setAlignmentX(Component.CENTER_ALIGNMENT);	
				lblAbout.setHorizontalAlignment(SwingConstants.CENTER);
	

        	aboutPanel.add(Box.createVerticalGlue()); 
        	aboutPanel.add(logoLabel);
        	aboutPanel.add(Box.createRigidArea(new Dimension(0, 20))); 
        	aboutPanel.add(lblAbout);
        	aboutPanel.add(Box.createVerticalGlue());
        	tabbedPane.addTab("About", aboutPanel);


		add(tabbedPane);				

	}

		public static void main(String[] args){

			SwingUtilities.invokeLater(() -> {
			
				new ContactManagementApplication().setVisible(true);

		});

	}


}