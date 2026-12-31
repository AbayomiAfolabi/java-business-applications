/*
 * File: PA3GUI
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
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.Scanner;
import java.util.Random;

public class PA3GUI extends JPanel {
   private JLabel lblFileName, lblAction;
   private JTextField txtFileName;
   private JButton btnDoneFile, btnEndProgram;
   private JComboBox<String> cboInfo;
   private JRadioButton rbtYWFile, rbtNWFile;
   private JPanel pnlRadio;

   private File file;
   private Scanner inputFile;
   private PrintWriter outputFile;

   /* create an array of Strings called 'personalInfo'
    * that will have two strings: "Print Records" and 
    * "Sort Records"
    */
   private String[] personalInfo = {"Print Records", "Sort Records"};
   
   private String fullName = "", firstName, lastName, oneLetter;
   private String bigRecord;
   private String[] bigRecordArray = new String[15];
   private int index = 0, age;
   private String tokens[];
   private boolean fileExist = false;
   private boolean writeFile = false;
   
   public PA3GUI() {
       /* create labels and text fields for the file
        * name and the next course of action
        */
      lblFileName = new JLabel("What is the input file name?");
      lblFileName.setFont(new Font(null, Font.PLAIN, 22));
      
      txtFileName = new JTextField(12);
      txtFileName.setFont(new Font(null, Font.PLAIN, 22));
      
      lblAction = new JLabel("What is your next course of action?");
      lblAction.setFont(new Font(null, Font.PLAIN, 22));

      // create a combo box for the two choices
      cboInfo = new JComboBox<String>(personalInfo);
      cboInfo.setFont(new Font(null, Font.PLAIN, 22));

      /* create radio buttons for
       * writing to file or not 
       * writing to file
       */
      rbtYWFile = new JRadioButton("Write to File", true);
      rbtYWFile.setFont(new Font(null, Font.PLAIN, 22));
      
      rbtNWFile = new JRadioButton("Do Not Write to File");
      rbtNWFile.setFont(new Font(null, Font.PLAIN, 22));

      /* organize the radio buttons */
      ButtonGroup group = new ButtonGroup();
      group.add(rbtYWFile);
      group.add(rbtNWFile);

      // create a subpanel for the radio buttons
      pnlRadio = new JPanel();
      pnlRadio.setLayout(new BoxLayout(pnlRadio, BoxLayout.X_AXIS));
      pnlRadio.setBorder(BorderFactory.createLineBorder(Color.BLACK));

      // add radio buttons to this subpanel
      pnlRadio.add(rbtYWFile);
      pnlRadio.add(Box.createRigidArea(new Dimension(5, 0)));
      pnlRadio.add(rbtNWFile);

      // create a button for entering file name
      btnDoneFile = new JButton("File Name Entered");
      btnDoneFile.setFont(new Font(null, Font.BOLD, 22));
      btnDoneFile.setBackground(Color.BLUE);
      btnDoneFile.setForeground(Color.WHITE);

      // create a button for ending the program
      btnEndProgram = new JButton("End Program");
      btnEndProgram.setFont(new Font(null, Font.BOLD, 22));
      btnEndProgram.setBackground(Color.RED);
      btnEndProgram.setForeground(Color.WHITE);

      // define listeners
      RadioListener outputFile = new RadioListener();
      CboListener cboList = new CboListener();
      FileListener buttonFile = new FileListener();
      EndProgramListener buttonEP = new EndProgramListener();

      // associate listener with appropriate control
      rbtYWFile.addActionListener(outputFile);
      rbtNWFile.addActionListener(outputFile);
      cboInfo.addActionListener(cboList);
      btnDoneFile.addActionListener(buttonFile);
      btnEndProgram.addActionListener(buttonEP);

      // add all controls to panel
      add(pnlRadio);
      add(lblFileName);
      add(txtFileName);
      add(btnDoneFile);
      add(lblAction);
      add(cboInfo);
      add(btnEndProgram);

      // set up size and control of panel
      setPreferredSize(new Dimension(360, 350));
      setBackground(Color.YELLOW);
   }  // end constructor PA3GUI
   
   
   /*--------------------Listeners--------------------*/
   
   private class RadioListener implements ActionListener
   {
      public void actionPerformed(ActionEvent event)
      {
         if (rbtYWFile.isSelected())
         {
            writeFile = true;
            try
            {
               outputFile = new PrintWriter("PA3Output.txt");
               System.out.printf("Will be writing to PA3Output.txt\n");
            }
            catch(FileNotFoundException e)
            {
               System.out.printf("Problem opening file\n");
            }
         }
         else if (rbtNWFile.isSelected())
         {
            writeFile = false;
            System.out.printf("Will NOT be writing to output file\n");
         }
         else
         {
            System.out.printf("Radio button error!!!\n");
         }
      }  // end method actionPerformed
   }  // end class RadioListener
   
   
   private class CboListener implements ActionListener 
   {
      public void actionPerformed(ActionEvent event) 
      {
         int selection;
         String output = "";
         
         if (fileExist == false)
         {
            System.out.printf("Action cannot be done since file has not been entered or confirmed\n");
            return;
         }
         
         selection = cboInfo.getSelectedIndex();
         
         switch(selection)
         {
            case 0:
               output = "Action: " + personalInfo[selection];
               
               if (writeFile == true && outputFile != null)
                  outputFile.printf("%s\n", output);
               
               System.out.printf("%s\n", output);
               printRecords(bigRecordArray, index);
               break;
               
            case 1:
               output = "Action: " + personalInfo[selection];
               
               if (writeFile == true && outputFile != null)
                  outputFile.printf("%s\n", output);
               
               System.out.printf("%s\n", output);
               selectionSort(bigRecordArray, index);
               break;
               
            default:
               System.out.printf("Combo box error!\n");
         }
      }  // end method actionPerfomed
   }  // end class CboListener

   
   private class FileListener implements ActionListener 
   {
      public void actionPerformed(ActionEvent event)
      {
         // see if the file exists
         try
         {  
            index = 0;
            file = new File(txtFileName.getText());
            inputFile = new Scanner(file);
            fileExist = true;
            
            while (inputFile.hasNext())
            {
               bigRecord = inputFile.nextLine();
               
               if (writeFile == true && outputFile != null)
                  outputFile.printf("Reading record %d: %s\n", index, bigRecord);
               
               System.out.printf("Reading record %d: %s\n", index, bigRecord);
               
               tokens = bigRecord.split(" ");
               
               lastName = modifyVowels(tokens[0]);
               lastName = lastName.toUpperCase();
               oneLetter = lastName.substring(0, 1);
               lastName = lastName.substring(1).toLowerCase();
               lastName = oneLetter + lastName;
               
               firstName = modifyVowels(tokens[1]);
               firstName = firstName.toUpperCase();
               
               fullName = firstName + " " + lastName;
               
               age = Integer.parseInt(tokens[2]);
               age = updateAge(age);
               tokens[2] = Integer.toString(age);
               
               bigRecordArray[index] = fullName + " " + tokens[2];
               index++;
            }
            
            inputFile.close();
         }   // end try statement
         
         catch(FileNotFoundException e)
         {
            System.out.printf("***The file %s does not exist.\n", txtFileName.getText());
            txtFileName.setText("");
            fileExist = false;
         }  // end catch clause
      }  // end method actionPerformed
   }  // end class FileListener
   
   private class EndProgramListener implements ActionListener 
   {
      public void actionPerformed(ActionEvent event)
      {
         goodBye();
      }  // end method actionPerformed
   }  // end class EndProgramListener

 
 
 
 /*--------------------method helpers--------------------*/
 
   public String modifyVowels(String name)
   {
      /* declare local variables */
      int num, index;
      String modifyName = "";
      
      num = name.length();
      
      for (index = 0; index < num; index++)
      {
         switch(name.charAt(index))
         {
            case '0':
               modifyName += "a";
               break;
            case '1':
               modifyName += "e";
               break;
            case '2':
               modifyName += "i";
               break;
            case '3':
               modifyName += "o";
               break;
            case '4':
               modifyName += "u";
               break;
            case '5':
               modifyName += "y";
               break;
            default:
               modifyName += name.charAt(index);
         }
      }
      
      return modifyName;
   }  // end method modifyVowels
 
   public int updateAge(int currentAge)
   {
      /* declare local variables */
      int number;
      Random rand = new Random();
      
      number = rand.nextInt(5);
      
      switch(number)
      {
         case 0:
            currentAge = currentAge + 1;
            break;
         case 1:
            currentAge = currentAge - 1;
            break;
         case 2:
            currentAge = currentAge + 2;
            break;
         default:
            currentAge = 21;
      }
      
      return currentAge;
   }  // end method updateAge
   
   public void printRecords(String[] data, int num)
   {
      int count;
      
      for (count = 0; count < num; count++)
      {
         if (writeFile == true && outputFile != null)
            outputFile.printf("Record %d: %s\n", count, data[count]);
         
         System.out.printf("Record %d: %s\n", count, data[count]);
      }
   }  // end method printRecords

   public void selectionSort(String[] data, int index)
   {
      //declare local variables
      int i, j, smallest;
      String temp;
      
      for (i = 0; i < index - 1; i++)
      {
         smallest = i;
         
         for (j = i + 1; j < index; j++)
         {
            if (data[j].compareTo(data[smallest]) < 0)
               smallest = j;
         }
         
         temp = data[i];
         data[i] = data[smallest];
         data[smallest] = temp;
      }
      
      if (writeFile == true && outputFile != null)
         outputFile.printf("Sorting of records successful!\n");
      
      System.out.printf("Sorting of records successful!\n");
   }  // end method selectionSort
  
   public void goodBye()
   {
      if (writeFile == true && outputFile != null)
      {
         outputFile.printf("This program was written by Abayomi Afolabi.\n");
         outputFile.printf("End of program.\n");
         outputFile.close();
      }
      
      System.out.printf("This program was written by Abayomi Afolabi.\n");
      System.out.printf("End of program.\n");
      System.exit(0);
   }   // end method goodBye

}  // end class PA3GUI
