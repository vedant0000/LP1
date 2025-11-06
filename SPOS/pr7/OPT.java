import java.util.*;

public class OPT {
    public static void main(String args[]) {
        int[] pages = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2, 3};
        int frames = 4;
        int[] memory = new int[frames];
        int fault = 0;

        // Initialize memory with -1
        Arrays.fill(memory, -1);

        for (int i = 0; i < pages.length; i++) {
            int page = pages[i];
            boolean found = false;

            // Check if page is in memory
            for (int j = 0; j < frames; j++) {
                if (memory[j] == page) {
                    found = true;
                    break;
                }
            }

            // If page not found: page fault handling
            if (!found) {
                fault++;

                // Check for empty frame
                int emptyIndex = -1;
                for (int j = 0; j < frames; j++) {
                    if (memory[j] == -1) {
                        emptyIndex = j;
                        break;
                    }
                }

                if (emptyIndex != -1) {
                    // Place page in empty frame
                    memory[emptyIndex] = page;
                } else {
                    // Find page to replace according to OPT
                    int indexToReplace = -1;
                    int farthest = i;

                    for (int j = 0; j < frames; j++) {
                        int k;
                        for (k = i + 1; k < pages.length; k++) {
                            if (memory[j] == pages[k]) {
                                if (k > farthest) {
                                    farthest = k;
                                    indexToReplace = j;
                                }
                                break; // Found next usage; break inner loop
                            }
                        }
                        if (k == pages.length) { // Page not used again
                            indexToReplace = j;
                            break;
                        }
                    }

                    if (indexToReplace == -1) indexToReplace = 0; // fallback

                    memory[indexToReplace] = page;
                }
            }
        }

        System.out.println("Total number of Page Faults: " + fault);
    }
}