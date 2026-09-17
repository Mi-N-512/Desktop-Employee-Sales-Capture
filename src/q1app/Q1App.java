/*Contributor 20/05/21 question 1 of cycle test
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package q1app;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Q1App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        
        String choice= "";
        String fname = "";
        String sname= "";
        String s1str= "";
         String s2str= "";
          String s3str= "";
           String s4str= "";
           double s1 = 0.0 , s2 =0.0 ,s3 =0.0 ,s4 = 0.0;
        do{
        choice = JOptionPane.showInputDialog("1.Add an employee + \n 2. Display if an employee has been selected to go to newyork \n3 Exit \n \n Enter an option between 1 and 3");
        switch (choice) {
            case "1":
                fname = JOptionPane.showInputDialog("Enter the first name");
                sname = JOptionPane.showInputDialog("Enter the surname");
                s1str = JOptionPane.showInputDialog("Enter first sales");
                  s2str = JOptionPane.showInputDialog("Enter 2nd sales");
                    s3str = JOptionPane.showInputDialog("Enter 3rd sales");
                      s4str = JOptionPane.showInputDialog("Enter 4th sales");
                      s1 = Double.parseDouble(s1str);
                       s2 = Double.parseDouble(s2str);
                        s3 = Double.parseDouble(s3str);
                         s4 = Double.parseDouble(s4str);
                         addEmp(fname,sname,s1,s2,s3,s4);
                break;
                  case "2":
                
                break;
                  case "3":
                
                break;
            default:
                JOptionPane.showInputDialog("Enter an option between 1 and 3");
        }
        
        }while(!choice.equals("3"));
        
        
        
        
        
    }
    
    public static void addEmp (String fn, String sn, double sa1, double sa2, double sa3, double sa4)
    {
        JOptionPane.showMessageDialog(null,"You have added " +fn + " " + sn + " " + "\n sales1 R: " + sa1  + "\n sales2  R: " + sa2  + "\n sales3 R: " + sa3  + "\n sales4 R: " + sa4);   

    }
    
    public static void qualify (){
    
    }
    
}
