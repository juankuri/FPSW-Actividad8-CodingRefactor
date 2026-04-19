import javax.swing.*;

class Test {

    public static void main(String args[]) {
        Items items = new Items();
        String menuInput;
        int selection;
        String menuText = "Enter 1 To Add Record  \n"
                + "Enter 2 To Search Record \n"
                + "Enter 3 To Delete Record \n"
                + "Enter 4 To Modify Record \n"
                + "Enter 5 To Display All Records \n"
                + "Enter 6 to Exit";
        while (true) {

            menuInput = JOptionPane.showInputDialog(menuText);
            if (menuInput == null) {
                JOptionPane.showMessageDialog(null, "Exiting...", "Info", JOptionPane.INFORMATION_MESSAGE);
                break;
            }

            menuInput = menuInput.trim();
            if (menuInput.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter an option", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            try {
                selection = Integer.parseInt(menuInput);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter a number from 1 to 6", "Error",
                        JOptionPane.ERROR_MESSAGE);
                continue;
            }

            if (selection < 1 || selection > 6) {
                JOptionPane.showMessageDialog(null, "Please enter a number from 1 to 6", "Error",
                        JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (selection) {

                case 1:
                    items.addRecord();
                    break;

                case 2:
                    items.searchRecord();
                    break;

                case 3:
                    items.deleteRecord();
                    break;

                case 4:
                    items.modifyRecord();
                    break;

                case 5:
                    items.allRecord();
                    break;

                case 6:
                    System.exit(0);
            }
        } // end while
    }// end of main
}// end of class