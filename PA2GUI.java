
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.io.*;
import java.util.Scanner;
import java.util.Random;

public class PA2GUI extends JPanel {

   private JLabel lblFileName, lblName;
   private JTextField txtFileName, txtName;
   private JButton btnClear, btnDoneFile, btnEndProgram;
   private JRadioButton rbtPStudents, rbtEStudents, rbtPCourses, rbtDStudents;
   private JPanel pnlRadio;
   private File file;
   private Scanner inputFile;
   private String fName, lName, classification;
   private int id, numStudents = 0, index, drop;

   private final int NUM_STUDENTS = 10;
   private final int CHANCE_OF_DROPPING = 3;
   private final int DROP_A_COURSE = 1;
   private Student[] allStudents = new Student[NUM_STUDENTS];
   private Random rand = new Random();
   private boolean fileExist = false;
   private boolean studentsEnrolled = false;

   public PA2GUI(){

      lblName = new JLabel("What is your last name?");
      lblName.setFont(new Font(null, Font.PLAIN,22));
      txtName = new JTextField(12);
      txtName.setFont(new Font(null, Font.PLAIN,22));

      lblFileName = new JLabel("What is the file name?");
      lblFileName.setFont(new Font(null, Font.PLAIN,22));
      txtFileName = new JTextField(12);
      txtFileName.setFont(new Font(null, Font.PLAIN,22));

      rbtPStudents = new JRadioButton("Print Students",true);
      rbtEStudents = new JRadioButton("Enroll Students");
      rbtPCourses = new JRadioButton("Print Courses");
      rbtDStudents = new JRadioButton("Drop Students");

      ButtonGroup group = new ButtonGroup();
      group.add(rbtPStudents);
      group.add(rbtEStudents);
      group.add(rbtPCourses);
      group.add(rbtDStudents);

      pnlRadio = new JPanel();
      pnlRadio.setBackground(Color.CYAN);
      pnlRadio.setLayout(new BoxLayout(pnlRadio, BoxLayout.X_AXIS));
      pnlRadio.setBorder(new LineBorder(Color.BLACK));

      pnlRadio.add(rbtPStudents);
      pnlRadio.add(rbtEStudents);
      pnlRadio.add(rbtPCourses);
      pnlRadio.add(rbtDStudents);

      btnDoneFile = new JButton("File Name Entered");
      btnEndProgram = new JButton("End Program");
      btnClear = new JButton("Clear");

      RadioListener buttonStudent = new RadioListener();
      FileListener buttonFile = new FileListener();
      ClearListener buttonClear = new ClearListener();
      EndProgramListener buttonEP = new EndProgramListener();

      rbtPStudents.addActionListener(buttonStudent);
      rbtEStudents.addActionListener(buttonStudent);
      rbtPCourses.addActionListener(buttonStudent);
      rbtDStudents.addActionListener(buttonStudent);

      btnDoneFile.addActionListener(buttonFile);
      btnClear.addActionListener(buttonClear);
      btnEndProgram.addActionListener(buttonEP);

      add(lblName);
      add(txtName);
      add(lblFileName);
      add(txtFileName);
      add(pnlRadio);
      add(btnClear);
      add(btnDoneFile);
      add(btnEndProgram);

      setPreferredSize(new Dimension(700,250));
      setBackground(Color.YELLOW);
   }

   private class RadioListener implements ActionListener{
      public void actionPerformed(ActionEvent event){
         Object source;

         if(fileExist == false){
            System.out.println("No action allowed since the file has not been confirmed.");
            return;
         }

         source = event.getSource();

         if(source == rbtPStudents)
            printStudents();
         else if(source == rbtEStudents)
            enrollStudents();
         else if(source == rbtPCourses)
            printCourses();
         else if(source == rbtDStudents)
            dropCourses();
      }
   }

   private class FileListener implements ActionListener{
      public void actionPerformed(ActionEvent event){
         try{
            file = new File(txtFileName.getText());
            inputFile = new Scanner(file);

            while(inputFile.hasNext()){
               fName = inputFile.next();
               lName = inputFile.next();
               id = inputFile.nextInt();
               classification = inputFile.next();

               allStudents[numStudents] = new Student(lName,fName,id,classification);
               numStudents++;
            }

            inputFile.close();
            fileExist = true;
         }
         catch(Exception e){
            System.out.printf("***The file %s does not exist.\n", txtFileName.getText());
            fileExist = false;
         }
      }
   }

   private class ClearListener implements ActionListener{
      public void actionPerformed(ActionEvent event){
         txtName.setText("");
         txtFileName.setText("");
         fileExist = false;
         studentsEnrolled = false;
         numStudents = 0;
      }
   }

   private class EndProgramListener implements ActionListener{
      public void actionPerformed(ActionEvent event){
         goodBye();
      }
   }

   public void printStudents(){
      System.out.printf("Welcome to %s University\n", txtName.getText());
      System.out.println("Here are your student's names:");

      for(index=0; index<numStudents; index++){
         System.out.printf("Student: %s %s %d %s\n",
            allStudents[index].getFirstName(),
            allStudents[index].getLastName(),
            allStudents[index].getID(),
            allStudents[index].getClassification());
      }
   }

   public void enrollStudents(){
      for(index=0; index<numStudents; index++){
         allStudents[index].enrollStudent();
      }
      studentsEnrolled = true;
      System.out.printf("Enrolling successful at %s University\n", txtName.getText());
   }

   public void printCourses(){

      if(studentsEnrolled == false){
         System.out.println("***Cannot print courses since students are not enrolled yet");
         return;
      }

      System.out.printf("Welcome to %s University\n", txtName.getText());
      System.out.println("Here are your student's courses:");

      for(index=0; index<numStudents; index++){
         allStudents[index].printStudentCourses();
      }
   }

   public void dropCourses(){

      if(studentsEnrolled == false){
         System.out.println("***Cannot drop courses since students are not enrolled yet.");
         return;
      }

      for(index=0; index<numStudents; index++){
         drop = rand.nextInt(CHANCE_OF_DROPPING);

         if(drop == DROP_A_COURSE)
            allStudents[index].dropCourse();
      }

      System.out.printf("Dropping successful at %s University\n", txtName.getText());
   }

   public void goodBye(){
      System.out.println("This program was written by Abayomi Afolabi.");
      System.out.println("End of program.");
      System.exit(0);
   }
}
