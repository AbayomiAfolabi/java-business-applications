
import java.util.Random;

public class Student {

   private final int COURSE_NUM = 6;
   private final int FIRST_OR_SECOND = 2;
   private final int POSSIBLE_COURSES = 2;

   private String firstName, lastName;
   private String classification;
   private int id;

   private String[] courses = new String[COURSE_NUM];
   private String[] studentCourses = new String[POSSIBLE_COURSES];

   public Student(String lName, String fName, int studentID, String classif)
   {
      setLastName(lName);
      setFirstName(fName);
      setID(studentID);
      setClassification(classif);
      setCourses();
   }

   public void setFirstName(String fName){ firstName = fName; }
   public void setLastName(String lName){ lastName = lName; }
   public void setID(int studentID){ id = studentID; }
   public void setClassification(String classif){ classification = classif; }

   public void setCourses()
   {
      courses[0] = "MAT 1093 Precalculus";
      courses[1] = "ENG 2413 Editing";
      courses[2] = "CHE 1073 Basic Chemistry";
      courses[3] = "PHI 2043 Introductory Logic";
      courses[4] = "BIO 1404 Biosciences I";
      courses[5] = "AST 1013 Introduction to Astronomy";
   }

   public String getFirstName(){ return firstName; }
   public String getLastName(){ return lastName; }
   public int getID(){ return id; }
   public String getClassification(){ return classification; }

   public void enrollStudent()
   {
      int first, second;
      Random rand = new Random();

      first = rand.nextInt(COURSE_NUM);
      second = rand.nextInt(COURSE_NUM);

      while(first == second)
         second = rand.nextInt(COURSE_NUM);

      studentCourses[0] = courses[first];
      studentCourses[1] = courses[second];
   }

   public void printStudentCourses()
   {
      for(int index = 0; index < POSSIBLE_COURSES; index++)
      {
         System.out.printf("Student #%d course: %s\n", getID(), studentCourses[index]);
      }
   }

   public void dropCourse()
   {
      Random rand = new Random();
      int dropThisCourse = rand.nextInt(FIRST_OR_SECOND);
      studentCourses[dropThisCourse] += " (DROPPED)";
   }
}
