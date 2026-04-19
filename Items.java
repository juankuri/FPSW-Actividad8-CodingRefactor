import javax.swing.*;

import java.util.*;

class Items {
    ArrayList<Data> items;

    // constructor
    public Items() {

        items = new ArrayList<Data>();
    }

    public void addRecord() {

        String n = JOptionPane.showInputDialog("Enter name");
        String add = JOptionPane.showInputDialog("Enter address");
        String pNum = JOptionPane.showInputDialog("Enter phone no");

        Data p = new Data(n, add, pNum);

        items.add(p);
        // TODO: data validations
    }

    public void searchRecord() {
        if (items.isEmpty() == false) {

            // TODO: only letters
            String var = JOptionPane.showInputDialog("Enter Name To Search ");

            for (int i = 0; i < items.size(); i++) {

                Data p = (Data) items.get(i);
                if (var.equals(p.name)) {
                    // t1 = true;

                    p.print();
                }

            } // end for
        } else {
            JOptionPane.showMessageDialog(null, "....SOrry ther is No any record ....");
        }

    } // end searchPerson

    // Delete the specific person from the record

    public void deleteRecord() {

        if (!(items.isEmpty())) {

            // TODO: data validations
            // TODO: clearer variable names
            String var = JOptionPane.showInputDialog("Enter Name To Delete ");

            for (int i = 0; i < items.size(); i++) {
                Data p = (Data) items.get(i);

                if (var.equals(p.name)) {
                    // TODO: useless and redundant variables, replace for: else {};
                    // t3 = true;
                    items.remove(i);
                    JOptionPane.showInputDialog("Record is Deleted ");
                }
            }
        } else {

            JOptionPane.showMessageDialog(null, "....SOrry ther is No any record ....");
        }
    }

    // TO display all the records

    public void allRecord() {

        if (items.size() == 0) {

            JOptionPane.showMessageDialog(null, "....SOrry No record is Found....");
        } else

            // TODO: if no records found, then:
            for (int i = 0; i < items.size(); i++) {
                Data p = (Data) items.get(i);

                JOptionPane.showMessageDialog(null,
                        " Record No:" + (i + 1) + "\n\nName: " + p.name + "\n Address: " + p.address + "\n phone no: "
                                + p.phoneNumber);

            }
    }

    // Modify records.
    public void modifyRecord() {
        if (items.isEmpty() == false) {

            String var = JOptionPane.showInputDialog("Enter Name To Modify ");
            for (int i = 0; i < items.size(); i++) {
                Data p = (Data) items.get(i);

                if (var.equals(p.name)) {
                    // t2 = true;
                    p.print();

                    items.remove(i);

                    // todo: really modify objetc, not just delete and create new one
                    String name = JOptionPane.showInputDialog("Enter new Name Last one is : " + p.name);
                    String add = JOptionPane.showInputDialog("Enter new address Last one is : " + p.address);
                    String pNum = JOptionPane.showInputDialog("Enter new phone no. last one is : " + p.phoneNumber);

                    Data p1 = new Data(name, add, pNum);
                    items.add(p1);
                    p1.print();
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "....SOrry ther is No any record ....");

        }

    }

}// end of class