/*
 * File: PA3Tester
 * 
 * Purpose: Read encrypted name/age records from a file, allow the user to print
 *          the records and sort the records using a GUI, and optionally write
 *          the output to PA3Output.txt.
 * 
 * Programmer: Abayomi Afolabi
 * 
 * Files: PA3Tester, PA3GUI
 */

import java.awt.*;
import javax.swing.JFrame;

public class PA3Tester {

   public static void main(String[] args) {
      int x, y; //used to center a frame

      /* create a frame and add a pane to
       * it and make it visible
       */
      JFrame frame = new JFrame("My PA3 program");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.getContentPane().add(new PA3GUI());
      frame.pack();
      frame.setVisible(true);
  
      // center the frame on the screen
      Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
      Dimension frameSize = frame.getSize();
      
      screenSize.height = screenSize.height / 2;
      screenSize.width = screenSize.width / 2;
      
      frameSize.height = frameSize.height / 2;
      frameSize.width = frameSize.width / 2;
      
      y = screenSize.height - frameSize.height;
      x = screenSize.width - frameSize.width;
      
      frame.setLocation(x, y);

   }  // end method main
}  // end class PA3Tester
