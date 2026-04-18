import javax.swing.*;

class Data {
        String n;
        String a;
        String pNum;//TODO: variable names
//parameterized constructor
    public Data(String n, String a, String p) {
    	
         this.n = n;
		 this.a = a;
		 this.pNum = p;
       }
    
//method for displaying person record on GUI 
    
    public void print( ) {
        //TODO: user messagges 
          JOptionPane.showMessageDialog(null, "Name: " + n + "\n Address: " +a + "\n phone no: " + pNum);
    }
   
}