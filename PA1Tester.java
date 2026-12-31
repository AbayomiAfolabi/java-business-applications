/*
 * File: PA1Tester
 *
 * Purpose: To create statistics about an employee's salary using a GUI,
 *          JOptionPane, and the console in Java.
 *
 * Programmer: Abayomi Afolabi
 *
 * Files: PA1Tester, PA1GUI
 */

import javax.swing.JFrame;

public class PA1Tester {

   public static void main(String[] args) {
      /* create a frame and add a pane
       * to it make it visible
       */
      JFrame frame = new JFrame("My PA1 program");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.getContentPane().add(new PA1GUI());
      frame.pack();
      frame.setVisible(true);

   }  // end method main

}  // end class PA1Tester
