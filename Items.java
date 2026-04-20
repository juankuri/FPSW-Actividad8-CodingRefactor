import javax.swing.*;

import java.util.*;

class Items {
    ArrayList<Data> records;

    // constructor
    public Items() {
        records = new ArrayList<Data>();
    }

    public void addRecord() {
        String nameInput = promptNonEmpty("Enter name:");
        if (nameInput == null) {
            return;
        }

        String addressInput = promptNonEmpty("Enter address:");
        if (addressInput == null) {
            return;
        }

        String phoneInput = promptNonEmpty("Enter phone number:");
        if (phoneInput == null) {
            return;
        }

        Data record = new Data(nameInput, addressInput, phoneInput);
        records.add(record);
    }

    public void searchRecord() {
        if (records.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No records available.");
            return;
        }

        String searchName = promptNonEmpty("Enter name to search:");
        if (searchName == null) {
            return;
        }

        for (int i = 0; i < records.size(); i++) {
            Data record = records.get(i);
            if (searchName.equalsIgnoreCase(record.getName())) {
                record.print();
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "No matching record found.");

    } // end searchPerson

    // Delete the specific person from the record

    public void deleteRecord() {

        if (records.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No records available.");
            return;
        }

        String deleteName = promptNonEmpty("Enter name to delete:");
        if (deleteName == null) {
            return;
        }

        for (int i = records.size() - 1; i >= 0; i--) {
            Data record = records.get(i);
            if (deleteName.equalsIgnoreCase(record.getName())) {
                records.remove(i);
                JOptionPane.showMessageDialog(null, "Record deleted.");
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "No matching record found.");
    }

    // TO display all the records

    public void allRecord() {
        if (records.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No records available.");
            return;
        }

        StringBuilder allRecordsMessage = new StringBuilder();
        for (int i = 0; i < records.size(); i++) {
            Data record = records.get(i);
            allRecordsMessage.append("Record No: ").append(i + 1).append("\n")
                    .append("Name: ").append(record.getName()).append("\n")
                    .append("Address: ").append(record.getAddress()).append("\n")
                    .append("Phone no: ").append(record.getPhoneNumber()).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, allRecordsMessage.toString());
    }

    // Modify records.
    public void modifyRecord() {
        if (records.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No records available.");
            return;
        }

        String targetName = promptNonEmpty("Enter name to modify:");
        if (targetName == null) {
            return;
        }

        for (int i = 0; i < records.size(); i++) {
            Data record = records.get(i);
            if (targetName.equalsIgnoreCase(record.getName())) {
                record.print();

                String newName = promptNonEmpty("Enter new name (current: " + record.getName() + "):");
                if (newName == null) {
                    return;
                }

                String newAddress = promptNonEmpty("Enter new address (current: " + record.getAddress() + "):");
                if (newAddress == null) {
                    return;
                }

                String newPhone = promptNonEmpty("Enter new phone number (current: " + record.getPhoneNumber() + "):");
                if (newPhone == null) {
                    return;
                }

                record.setName(newName);
                record.setAddress(newAddress);
                record.setPhoneNumber(newPhone);
                record.print();
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "No matching record found.");

    }

    private String promptNonEmpty(String message) {
        String input = JOptionPane.showInputDialog(message);
        if (input == null) {
            JOptionPane.showMessageDialog(null, "Operation cancelled by user.");
            return null;
        }

        input = input.trim();
        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Input cannot be empty. Please try again.");
            return null;
        }

        return input;
    }

}// end of class