package tetris;

import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author arthu
 */
public class Tetris {

    public static void main(String[] args) {

        int nbCols = 7;
        int nbRows = 4;
        int cellWidth = 10;

        int delay = 0;
        int period = 100;

        Grid g = new Grid(nbCols, nbRows, cellWidth);

        System.out.println(g);

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            int step = 0;

            @Override
            public void run() {
                g.collapseSand();
                g.print();
            }
        }, delay, period);
    }

}
