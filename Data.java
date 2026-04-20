import javax.swing.*;

class Data {
    private String name;
    private String address;
    private String phoneNumber;

    // parameterized constructor
    public Data(String name, String address, String phoneNumber) {

        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // method for displaying person record on GUI

    public void print() {
        String message = String.format("Name: %s\nAddress: %s\nPhone no: %s", name, address, phoneNumber);
        JOptionPane.showMessageDialog(null, message);
    }

}