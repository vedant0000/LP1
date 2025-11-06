import java.util.*;

public class LRU {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("!==== LRU PAGE REPLACEMENT ALGORITHM ====!");

        // Taking input from user
        System.out.print("Enter total number of pages: ");
        int num = sc.nextInt();
        System.out.print("Enter capacity of the memory: ");
        int frames = sc.nextInt();
        int[] pages = new int[num];
        int[] memory = new int[frames];
        int[] reuse = new int[frames];
        int fault = 0;
        int hit = 0;
        int use = 0;

        for(int i = 0; i < frames; i ++) {
            memory[i] = -1;
            reuse[i] = 0;
        }

        for(int page : pages) {
            boolean found = false;
            for(int i = 0; i < frames; i++) {
                if(memory[i] == page) {
                    hit++;
                    found = true;
                    reuse[i] = use++;
                    break;
                }
            }

            if(!found) {
                fault++;
                int lru = 0;
                int mintime = reuse[0];

                for(int i = 0; i < frames; i++) {
                    if(reuse[i] < mintime) {
                        mintime = reuse[i];
                        lru = i;
                    }
                }

                memory[lru] = page;
                reuse[lru] = use++;
            }
        }

        System.out.println("Total Page Faults: " + fault);
        System.out.println("Total Page Hits: " + hit);

    }
}