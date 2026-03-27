////////////////////////////////////////////////////
// Contacts using Java Swing                      //
//                                                //
//                                                //
//                                                //
///////////////////////////////////////////////////

	//---Imports---
	import javax.swing.*;
	import javax.swing.table.DefaultTableModel;
	import java.awt.*;
	import java.awt.event.ActionListener;
	import java.awt.event.ActionEvent;
	import java.sql.ResultSet;

	public class Contacts extends JFrame {
	
		//---Fields---
    		private JTextField txtName, txtPhone, txtAddress, txtEmail;
    		private JTable contactsTable;
    		private DefaultTableModel tableModel;
    		private JButton btnAdd, btnDelete, btnUpdate;
    		private JComboBox<String> comboBox;
		private SQLAccess sqlAccess;
		private int contactId;

		//---Constructor---
    		public Contacts(String driver,String connstr) {
        		setTitle("Contacts");
        		setSize(500, 500);
        		setLayout(new BorderLayout());

        	// ---Top Row---
        	JPanel topRow = new JPanel();
        	topRow.setPreferredSize(new Dimension(0, 250));
        	topRow.setLayout(new BorderLayout());
        	topRow.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ---Bottom Row---
        	JPanel bottomRow = new JPanel(new BorderLayout());

        // ---Panel 1 : Labels + TextFields + ComboBox---
        	JPanel panel1 = new JPanel(new GridLayout(5, 2, 10, 10));

        	txtName    = new JTextField();
        	txtPhone   = new JTextField();
        	txtAddress = new JTextField();
        	txtEmail   = new JTextField();
        	comboBox   = new JComboBox<>(new String[]{});

        	panel1.add(new JLabel("Name"));
        	panel1.add(txtName);
        	panel1.add(new JLabel("Phone"));
        	panel1.add(txtPhone);
        	panel1.add(new JLabel("Address"));
        	panel1.add(txtAddress);
        	panel1.add(new JLabel("Email"));
        	panel1.add(txtEmail);
        	panel1.add(new JLabel("Group"));
        	panel1.add(comboBox);

        // ---Panel 2 : Buttons---
        	JPanel panel2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        	btnAdd    = new JButton("Add");
        	btnDelete = new JButton("Delete");
        	btnUpdate = new JButton("Update");
        	panel2.add(btnAdd);
        	panel2.add(btnDelete);
        	panel2.add(btnUpdate);

        	topRow.add(panel1, BorderLayout.NORTH);
        	topRow.add(panel2, BorderLayout.CENTER);

		

        // ---Table---
        	tableModel = new DefaultTableModel(new String[]{"Si.No", "Name", "Phone", "Address", "Email", "Group"}, 0);
        	contactsTable = new JTable(tableModel);
        	JScrollPane pane = new JScrollPane(contactsTable);
        	bottomRow.add(pane, BorderLayout.CENTER);

        	add(topRow, BorderLayout.NORTH);
        	add(bottomRow, BorderLayout.CENTER);


	//---DB connection---
		sqlAccess = getConnection(driver,connstr);
		populateGroups();
		prepopulateData();

	

	//---Selection listener----
		contactsTable.getSelectionModel().addListSelectionListener(e -> {
    			if (!e.getValueIsAdjusting() && contactsTable.getSelectedRow() >= 0) {
        			int row = contactsTable.getSelectedRow(); 
        			contactId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        			txtName.setText(tableModel.getValueAt(row, 1).toString());
        			txtPhone.setText(tableModel.getValueAt(row, 2).toString());
        			txtAddress.setText(tableModel.getValueAt(row, 3).toString());
        			txtEmail.setText(tableModel.getValueAt(row, 4).toString());
        			comboBox.setSelectedItem(tableModel.getValueAt(row, 5).toString());
    			}
		});


	//---Add Button---
		btnAdd.addActionListener(new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				String name = txtName.getText();	
				String phone = txtPhone.getText();
				String address = txtAddress.getText();
				String email = txtEmail.getText();
				String group = comboBox.getSelectedItem() != null ? comboBox.getSelectedItem().toString() : "";
				String query = "insert into Contacts (Name, Phone, Address, Email, GroupName) "
                             	+ "values ('" + name + "', '" + phone + "', '"
                             	+ address + "', '" + email + "', '" + group + "');";
				System.out.println(query);
                		sqlAccess.executeNonQuery(query);
                		prepopulateData();
                		reset();	
			}
    		});


	//---Delete Button---
		btnDelete.addActionListener(new ActionListener() {
            		@Override
            		public void actionPerformed(ActionEvent e) {
                		String query = "delete from Contacts where SiNo = " + contactId + ";";
                		System.out.println(query);
                		sqlAccess.executeNonQuery(query);
                		prepopulateData();
                		reset();
            		}
        	});

	//---Update Button---
		btnUpdate.addActionListener(new ActionListener() {
            		@Override
            		public void actionPerformed(ActionEvent e) {
                		String name    = txtName.getText();
                		String phone   = txtPhone.getText();
                		String address = txtAddress.getText();
                		String email   = txtEmail.getText();
                		String group   = comboBox.getSelectedItem() != null
                                 ? comboBox.getSelectedItem().toString() : "";
                		String query = "update Contacts set "
                             	+ "Name = '" + name + "', "
                             	+ "Phone = '" + phone + "', "
                             	+ "Address = '" + address + "', "
                             	+ "Email = '" + email + "', "
                             	+ "GroupName = '" + group + "' "
                             	+ "WHERE SiNo = " + contactId + ";";
                	System.out.println(query);
                	sqlAccess.executeNonQuery(query);
                	prepopulateData();
                	reset();
            		}
        	});
    	}


	//--- Connection----
		private SQLAccess getConnection(String driver, String connStr) {
        		try {
            			SQLAccess sqlAccess = new SQLAccess(driver);
            			sqlAccess.open(connStr);
            			return sqlAccess;
        		} catch (Exception e) {
            			System.out.println(e);
            			return null;
        		}
    		}
 


	//--- Populate Group ComboBox from DB ---
		private void populateGroups(){
			try{
				comboBox.removeAllItems();
				ResultSet resultSet = sqlAccess.execute("select GrpName from ContactGroups;");
				while (resultSet.next()){
				comboBox.addItem(resultSet.getString(1));
			}
		} catch(Exception e){	
				System.out.println(e);
		}
	      }

	//--- Load table data---
		private void prepopulateData(){
			try{
				tableModel.setRowCount(0);
				ResultSet resultSet = sqlAccess.execute("select * from Contacts;");
				while(resultSet.next()){
					Object[] row = {
						resultSet.getInt(1),
						resultSet.getString(2),
						resultSet.getString(3),
						resultSet.getString(4),
						resultSet.getString(5),
						resultSet.getString(6)
					};
					tableModel.addRow(row);
				}
			} catch(Exception e){
				System.out.println(e);
			}
		}


	//--- Reset input fields---	
		private void reset() {
			txtName.setText("");
			txtPhone.setText("");
			txtAddress.setText("");
			txtEmail.setText("");
			comboBox.setSelectedIndex(comboBox.getItemCount() > 0?0 : -1);
		}


	}
