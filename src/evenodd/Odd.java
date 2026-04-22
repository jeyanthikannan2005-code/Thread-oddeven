package evenodd;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Odd extends Thread{
    @Override
    public void run()
    {
        for (int i = 0; i < 20; i++) {
            if(i%2!=0)
            {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Logger.getLogger(Odd.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
}
}
