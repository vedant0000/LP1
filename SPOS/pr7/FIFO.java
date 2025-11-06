import java.util.*;

public class FIFO {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int fault = 0, hit = 0, index = 0;

        System.out.println("!==== FIFO PAGE REPLACEMENT ALGORITHM ====!");
        
        // Taking input from user
        System.out.print("Enter total number of pages: ");
        int num = sc.nextInt();
        System.out.print("Enter capacity of the memory: ");
        int capacity = sc.nextInt();
        int[] pages = new int[num];
        int[] memory = new int[capacity];
        
        System.out.println("\n!=== Enter page references values ===!");
        for(int i = 0; i < num; i++) {
            System.out.print("Enter value " + (i + 1) + " :");
            pages[i] = sc.nextInt();

            if(i < capacity) {
                memory[i] = -1;
            }
        }

        // Main Logic
        for(int page : pages) {
            boolean found = false;
            for(int i = 0; i < capacity; i++) {
                if(memory[i] == page) {
                    found = true;
                    hit++;
                    break;
                }
            }

            if(!found) {
                memory[index] = page;
                index = (index + 1) % capacity;
                fault++;
            }
        }

        System.out.println("Total page fault: " + fault);
        System.out.println("Total page hit: " + hit);
    }
}