import javax.swing.*;
import java.awt.event.*;

public class VehicleFrame extends JFrame
        implements ActionListener {

    JLabel titleLabel;
    JLabel vehicleLabel;
    JLabel countLabel;

    JTextField vehicleField;

    JButton addButton;
    JButton removeButton;

    JTextArea displayArea;

    public VehicleFrame() {

        setTitle("Vehicle Tracking System");
        setSize(600, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        titleLabel =
                new JLabel("VEHICLE TRACKING AND COUNTING");

        titleLabel.setBounds(180, 20, 250, 30);
        add(titleLabel);

        vehicleLabel =
                new JLabel("Vehicle Number:");

        vehicleLabel.setBounds(50, 80, 120, 25);
        add(vehicleLabel);

        vehicleField = new JTextField();

        vehicleField.setBounds(180, 80, 200, 25);
        add(vehicleField);

        addButton = new JButton("Add Vehicle");

        addButton.setBounds(100, 130, 140, 35);
        addButton.addActionListener(this);
        add(addButton);

        removeButton = new JButton("Remove Vehicle");

        removeButton.setBounds(280, 130, 140, 35);
        removeButton.addActionListener(this);
        add(removeButton);

        countLabel = new JLabel("Total Vehicles: 0");

        countLabel.setBounds(50, 190, 200, 25);
        add(countLabel);

        displayArea = new JTextArea();

        JScrollPane scrollPane =
                new JScrollPane(displayArea);

        scrollPane.setBounds(50, 230, 480, 140);

        add(scrollPane);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String vehicleNo =
                vehicleField.getText().trim();

        if (vehicleNo.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter Vehicle Number");

            return;
        }

        if (e.getSource() == addButton) {

            VehicleTracker.addVehicle(vehicleNo);

        } else if (e.getSource() == removeButton) {

            VehicleTracker.removeVehicle(vehicleNo);
        }

        countLabel.setText(
                "Total Vehicles: "
                + VehicleTracker.getCount());

        displayArea.setText(
                VehicleTracker.getVehicles());

        vehicleField.setText("");
    }

    public static void main(String[] args) {

        new VehicleFrame();
    }
}