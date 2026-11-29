package disk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CLookScheduler implements DiskScheduler {

    public String getName() {
        return "C-LOOK (Circular LOOK)";
    }

    public List<Integer> schedule(int[] requests, int head, int diskSize, boolean towardHigher) {
        int[] sorted = requests.clone();
        Arrays.sort(sorted);               
        // smallest to largest
        
        List<Integer> path = new ArrayList<Integer>();
        path.add(head);

        if (towardHigher) {
            for (int r : sorted) {
                if (r >= head) path.add(r);
            }
            //first request added here is the jump
            for (int r : sorted) {
                if (r < head) path.add(r);
            }
        } else {
            for (int i = sorted.length - 1; i >= 0; i--) {
                if (sorted[i] <= head) path.add(sorted[i]);
            }
            for (int i = sorted.length - 1; i >= 0; i--) {
                if (sorted[i] > head) path.add(sorted[i]);
            }
        }
        return path;
    }
}
