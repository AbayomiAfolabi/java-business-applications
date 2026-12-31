
import javax.swing.JFrame;
import java.awt.*;

public class PA2Tester {

   public static void main(String[] args) {

      int x, y;

      JFrame frame = new JFrame("My PA2 program");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.getContentPane().add(new PA2GUI());
      frame.pack();
      frame.setVisible(true);

      Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
      Dimension frameSize = frame.getSize();

      screenSize.height = screenSize.height / 2;
      screenSize.width = screenSize.width / 2;

      frameSize.height = frameSize.height / 2;
      frameSize.width = frameSize.width / 2;

      y = screenSize.height - frameSize.height;
      x = screenSize.width - frameSize.width;

      frame.setLocation(x,y);
   }
}
