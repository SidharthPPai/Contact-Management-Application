////////////////////////////////////////////////////
// Contact Groups using Java Swing                //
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

public class ContactGroups extends JFrame{
	//---Instance variables declaration for Contact Groups---
	private JTextField txtName, txtDesc;
	private JTable contactGroupTable;
	private DefaultTableModel tableModel;
	private JButton btnAdd , btnDelete , btnUpdate;
	private SQLAccess sqlAccess;
	private int grpId;
	
	public ContactGroups(String driver, String connstr){

		setTitle("Contact Management Application");
		setSize(500,500);
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		JPanel topRow = new JPanel();
		topRow.setPreferredSize(new Dimension(0, 150));  // fixed height row
		topRow.setLayout(new BorderLayout());
		topRow.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel bottomRow = new JPanel();
		bottomRow.setPreferredSize(new Dimension(0, 150)); // taller row


		// Panel 1 - Name and Description Label and textbox
		JPanel panel1 = new JPanel(new GridLayout(2,2,10,10));
		//panel1.setLayout(new FlowLayout(10,10,10,10));	
		txtName = new JTextField();
		panel1.add(new JLabel("Name"));
		panel1.add(txtName);
		panel1.add(new JLabel("Description"));
		txtDesc = new JTextField();
		panel1.add(txtDesc);
		topRow.add(panel1);
		
		// Panel 2 - Buttons to the frame : Add delete update
		JPanel panel2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		// panel2.setLayout(new GridLayout(10,10,10,10));

		btnAdd = new JButton("Add");
		btnDelete = new JButton("Delete");
		btnUpdate = new JButton("Update");
		panel2.add(btnAdd);
		panel2.add(btnDelete);
		panel2.add(btnUpdate);
		topRow.add(panel2);

		topRow.add(panel1, BorderLayout.NORTH);
		topRow.add(panel2, BorderLayout.CENTER);

		//Panel 3 - Table for Displaying all the contents
		tableModel = new DefaultTableModel(new String[]{"Si.No","Name","Description"},0);
		contactGroupTable = new JTable(tableModel);
		JScrollPane pane = new JScrollPane(contactGroupTable);

		bottomRow.add(pane);

		add(topRow, BorderLayout.NORTH);
		add(bottomRow, BorderLayout.CENTER);

		sqlAccess = getConnection(driver, connstr);
		
		prepopulateData();

		contactGroupTable.getSelectionModel().addListSelectionListener(e -> {
            		if (!e.getValueIsAdjusting() && contactGroupTable.getSelectedRow() >= 0) {
                		grpId = Integer.parseInt(tableModel.getValueAt(contactGroupTable.getSelectedRow(), 0).toString());											txtName.setText(tableModel.getValueAt(contactGroupTable.getSelectedRow(), 1).toString());
                		txtDesc.setText(tableModel.getValueAt(contactGroupTable.getSelectedRow(), 2).toString());
            		}
        	});


		// Add button - to add the data in the database
		btnAdd.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				String gname = txtName.getText();
				String gdesc = txtDesc.getText();
				String query = "insert into ContactGroups (GrpName, GrpDesc) values ('"+ gname +"','"+ gdesc +"');";
				System.out.println(query);
				System.out.println(sqlAccess);
				sqlAccess.executeNonQuery(query);
				prepopulateData();
				reset();
			}
		});


		// Delete Button - to remove data from the table
		btnDelete.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e){
				
				String gname = txtName.getText();
				String gdesc = txtDesc.getText();
				String query = "delete from ContactGroups where SiNo ="+grpId+";";
				System.out.println(query);
				System.out.println(sqlAccess);
				sqlAccess.executeNonQuery(query);
				prepopulateData();
				reset();
				
			}
		});


	
		// Update Buton - to manupulate data in the table
		btnUpdate.addActionListener(new ActionListener() {


			@Override
			public void actionPerformed(ActionEvent e){

				String gname = txtName.getText();
				String gdesc = txtDesc.getText();
				String query = "update ContactGroups set GrpName='"+gname+"', GrpDesc = '"+gdesc+"' where SiNo = "+grpId+";";
				System.out.println(query);
				sqlAccess.executeNonQuery(query);
				prepopulateData();
				reset();
			}

		});


	}

		
		private SQLAccess getConnection(String driver, String connstr) {
			
			try {
				SQLAccess sqlAccess = new SQLAccess(driver);
				sqlAccess.open(connstr);
				return sqlAccess;
			} catch(Exception e) {
				System.out.println(e);
				return null;
			}

		}
	
		private void prepopulateData() {
			try { 			
				tableModel.setRowCount(0); // clear table model
				String query = "select * from ContactGroups";
				ResultSet resultset = sqlAccess.execute(query);
				Object[] rows;
				while(resultset.next()) {
					rows = new Object[]{resultset.getInt(1), resultset.getString(2), resultset.getString(3)};
					tableModel.addRow(rows);
				}
			} catch(Exception e) {
				System.out.println(e);
			}

		}

		private void reset() {
			txtName.setText("");
			txtDesc.setText("");
		}
}
