/*
 * File: PA1GUI
 *
 * Purpose: To create statistics about an employee's salary using a GUI,
 *          JOptionPane, and the console in Java.
 *
 * Programmer: Abayomi Afolabi
 *
 * Files: PA1Tester, PA1GUI
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PA1GUI extends JPanel {
   /* declare variables/controls to
    * be used in program
    */
   private JLabel lblFirstName, lblLastName, lblSalary;
   private JTextField txtFirstName, txtLastName, txtSalary;
   private JButton btnSalary, btnClear, btnConfirmPerson, btnEndProgram;
   private String selectionStr;
   private int selection;
   private Boolean exitLoop1, exitLoop2, readyToConfirmPerson;

   final double MAX_SALARY = 120000.00;
   final double MIN_SALARY = 12000.00;
   final double MIDDLE_SALARY = 50000.00;
   final int MAX_SELECTION = 6;
   final int MAX_REP = 7;
   final int NUM_MONTHS = 12;

   double yearlySalary, monthlySalary;

   public PA1GUI()
   {
      // initialize boolean variables
      exitLoop1 = false;
      exitLoop2 = false;
      readyToConfirmPerson = false;

      // create labels and text fields
      lblFirstName = new JLabel("What is your first name?");
      lblFirstName.setFont(new Font(null, Font.PLAIN, 22));
      txtFirstName = new JTextField(12);
      txtFirstName.setFont(new Font(null, Font.PLAIN, 22));

      lblLastName = new JLabel("What is your last name?");
      lblLastName.setFont(new Font(null, Font.PLAIN, 22));
      txtLastName = new JTextField(12);
      txtLastName.setFont(new Font(null, Font.PLAIN, 22));

      lblSalary = new JLabel("What is your yearly salary?");
      lblSalary.setFont(new Font(null, Font.PLAIN, 22));
      txtSalary = new JTextField(12);
      txtSalary.setFont(new Font(null, Font.PLAIN, 22));

      // create buttons
      btnSalary = new JButton("Check Salary");
      btnSalary.setFont(new Font(null, Font.PLAIN, 22));

      btnEndProgram = new JButton("End Program");
      btnEndProgram.setFont(new Font(null, Font.PLAIN, 22));

      btnClear = new JButton("Clear");
      btnClear.setFont(new Font(null, Font.PLAIN, 22));

      btnConfirmPerson = new JButton("Confirm Personal Information");
      btnConfirmPerson.setFont(new Font(null, Font.PLAIN, 22));

      // define listeners
      SalaryListener buttonSalary = new SalaryListener();
      ClearListener buttonClear = new ClearListener();
      PersonConfirmListener buttonPersonConfirm = new PersonConfirmListener();
      EndProgramListener buttonEP = new EndProgramListener();

      // connect buttons to listeners
      btnSalary.addActionListener(buttonSalary);
      btnClear.addActionListener(buttonClear);
      btnConfirmPerson.addActionListener(buttonPersonConfirm);
      btnEndProgram.addActionListener(buttonEP);

      // add controls in required order
      add(lblFirstName);
      add(txtFirstName);
      add(lblLastName);
      add(txtLastName);
      add(lblSalary);
      add(txtSalary);
      add(btnSalary);
      add(btnConfirmPerson);
      add(btnClear);
      add(btnEndProgram);

      // set panel size and color
      setPreferredSize(new Dimension(600, 250));
      setBackground(Color.YELLOW);

   }  // end constructor PA1GUI


   /*--------------------Listeners--------------------*/

   private class SalaryListener implements ActionListener
   {
      public void actionPerformed(ActionEvent event)
      {
         try {
            // get salary from text field
            yearlySalary = Double.parseDouble(txtSalary.getText());

            // check salary range
            if (yearlySalary >= MIN_SALARY && yearlySalary <= MAX_SALARY) {
               readyToConfirmPerson = true;
               System.out.printf("Salary is valid.%n");
            }
            else {
               readyToConfirmPerson = false;
               System.out.printf("Error! Invalid salary, must be between $12,000.00 and $120,000.00%n");
               System.out.printf("Re-enter yearly salary:%n");
               JOptionPane.showMessageDialog(null,
                     "Error! Invalid salary. Must be between $12000.0 and $120000.0\nRe-enter yearly salary.",
                     "Error!",
                     JOptionPane.ERROR_MESSAGE);
               txtSalary.setText("");
            }
         }
         catch (NumberFormatException e) {
            readyToConfirmPerson = false;
            System.out.printf("Error! Invalid salary, must be between $12,000.00 and $120,000.00%n");
            System.out.printf("Re-enter yearly salary:%n");
            JOptionPane.showMessageDialog(null,
                  "Error! Invalid salary. Must be between $12000.0 and $120000.0\nRe-enter yearly salary.",
                  "Error!",
                  JOptionPane.ERROR_MESSAGE);
            txtSalary.setText("");
         }

      }  // end method actionPerformed

   }  // end class SalaryListener

   private class EndProgramListener implements ActionListener
   {
      public void actionPerformed(ActionEvent event)
      {
         goodBye();
      }  // end method actionPerformed
   }  // end class EndProgramListener


   private class PersonConfirmListener implements ActionListener
   {
      public void actionPerformed(ActionEvent event)
      {
         if (readyToConfirmPerson == false) {
            System.out.printf("Error. You must check the validity of the salary!%n");
         }
         else {
            exitLoop1 = false;

            do {
               try {
                  // show menu options
                  selectionStr = JOptionPane.showInputDialog(null,
                        "1 - Raise\n" +
                        "2 - Demote\n" +
                        "3 - Promote\n" +
                        "4 - Monthly salary\n" +
                        "5 - Print name\n" +
                        "6 - Exit\n\n" +
                        "Enter your selection");

                  if (selectionStr == null) {
                     exitLoop1 = true;
                  }
                  else {
                     selection = Integer.parseInt(selectionStr);

                     if (selection >= 1 && selection <= MAX_SELECTION) {
                        processAnswer(selection);
                     }
                     else {
                        System.out.printf("Error. Selection must be between 1 and 6. Please try again.%n");
                     }
                  }
               }
               catch (NumberFormatException e) {
                  System.out.printf("Error. Selection must be between 1 and 6. Please try again.%n");
               }
            } while (exitLoop1 == false);
         }
      }   // end method actionPerformed
   }   // end class PersonConfirmListener

   private class ClearListener implements ActionListener
   {
      public void actionPerformed(ActionEvent event)
      {
         // clear text fields
         txtFirstName.setText("");
         txtLastName.setText("");
         txtSalary.setText("");

         // reset boolean variables
         exitLoop1 = false;
         exitLoop2 = false;
         readyToConfirmPerson = false;
      }  //end method actionPerformed
   }  // end class ClearListener

   /*--------------------method helpers--------------------*/

   public void processAnswer(int num)
   {
      // declare local variables
      int i, rep;
      String repStr;
      String firstName = txtFirstName.getText();
      String lastName = txtLastName.getText();

      switch (num) {
         case 1:
            // give raise of 5 percent
            yearlySalary = yearlySalary * 1.05;
            System.out.printf("%s %s got a raise! New salary: $%,.2f%n",
                  firstName, lastName, yearlySalary);
            break;

         case 2:
            // demote employee
            if (yearlySalary > MIDDLE_SALARY) {
               yearlySalary = yearlySalary - 5000.00;
            }
            else {
               yearlySalary = yearlySalary - 3000.00;
            }
            System.out.printf("%s %s has been demoted! New salary: $%,.2f%n",
                  firstName, lastName, yearlySalary);
            break;

         case 3:
            // promote employee
            yearlySalary = yearlySalary * 2;
            System.out.printf("%s %s got promoted and works at the administration level! New salary: $%,.2f%n",
                  firstName, lastName, yearlySalary);
            break;

         case 4:
            // calculate monthly salary
            monthlySalary = yearlySalary / NUM_MONTHS;
            System.out.printf("The monthly salary for %s %s is: $%,.2f%n",
                  firstName, lastName, monthlySalary);
            break;

         case 5:
            // print name multiple times
            exitLoop2 = false;

            do {
               try {
                  repStr = JOptionPane.showInputDialog(null,
                        "How many times do you want to print the name? (must be between 1 and 7)");

                  if (repStr == null) {
                     exitLoop2 = true;
                  }
                  else {
                     rep = Integer.parseInt(repStr);

                     if (rep >= 1 && rep <= MAX_REP) {
                        exitLoop2 = true;

                        for (i = 1; i <= rep; i++) {
                           System.out.printf("Name: %s %s%n", firstName, lastName);
                        }
                     }
                     else {
                        System.out.printf("Error. Value must between 1 and 7.%n");
                     }
                  }
               }
               catch (NumberFormatException e) {
                  System.out.printf("Error. Value must between 1 and 7.%n");
               }
            } while (exitLoop2 == false);
            break;

         case 6:
            // exit menu loop
            exitLoop1 = true;
            break;

         default:
            System.out.printf("Error! Invalid entry. Please try again!%n");
            break;
      }

   }   // end processAnswer

   public void goodBye()
   {
      System.out.printf("This program was written by Abayomi Afolabi.%n");
      System.out.printf("End of program.%n");
      System.exit(0);
   }   // end method goodBye

}   // end class PA1GUI
