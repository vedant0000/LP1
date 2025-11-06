public class Memory {
    public static void main(String[] args) {
        int[] blockSize = {100, 500, 200, 300, 600}; // Sizes of memory blocks available
        int[] processSize = {212, 417, 112, 426};    // Sizes of processes that need memory

        // We clone blockSize so each strategy starts with fresh blocks
        firstFit(blockSize.clone(), processSize);    // Call First Fit method
        bestFit(blockSize.clone(), processSize);     // Call Best Fit method
        worstFit(blockSize.clone(), processSize);    // Call Worst Fit method
    }

    // First Fit Algorithm
    static void firstFit(int[] blockSize, int[] processSize) {
        int[] allocation = new int[processSize.length]; // Store which block each process gets
        for (int i = 0; i < allocation.length; i++) allocation[i] = -1; // -1 means not allocated

        // For each process, find first block large enough
        for (int i = 0; i < processSize.length; i++) {
            for (int j = 0; j < blockSize.length; j++) {
                // If current block is big enough
                if (blockSize[j] >= processSize[i]) {
                    allocation[i] = j;        // Assign block j to process i
                    blockSize[j] -= processSize[i]; // Reduce available size in block
                    break;                   // Stop searching for this process
                }
            }
        }
        System.out.println("First Fit:");
        printAllocation(allocation, processSize); // Print result
    }

    // Best Fit Algorithm
    static void bestFit(int[] blockSize, int[] processSize) {
        int[] allocation = new int[processSize.length]; // Store block indices
        for (int i = 0; i < allocation.length; i++) allocation[i] = -1;

        for (int i = 0; i < processSize.length; i++) {
            int bestIdx = -1;
            // Find the smallest block large enough for the process
            for (int j = 0; j < blockSize.length; j++) {
                if (blockSize[j] >= processSize[i]) {
                    if (bestIdx == -1 || blockSize[j] < blockSize[bestIdx])
                        bestIdx = j; // Update bestIdx to smaller suitable block
                }
            }
            // If a block was found, allocate process to it
            if (bestIdx != -1) {
                allocation[i] = bestIdx;
                blockSize[bestIdx] -= processSize[i];
            }
        }
        System.out.println("Best Fit:");
        printAllocation(allocation, processSize);
    }

    // Worst Fit Algorithm
    static void worstFit(int[] blockSize, int[] processSize) {
        int[] allocation = new int[processSize.length];
        for (int i = 0; i < allocation.length; i++) allocation[i] = -1;

        for (int i = 0; i < processSize.length; i++) {
            int worstIdx = -1;
            // Find the largest block large enough for the process
            for (int j = 0; j < blockSize.length; j++) {
                if (blockSize[j] >= processSize[i]) {
                    if (worstIdx == -1 || blockSize[j] > blockSize[worstIdx])
                        worstIdx = j; // Update worstIdx to larger suitable block
                }
            }
            // If a block was found, allocate process to it
            if (worstIdx != -1) {
                allocation[i] = worstIdx;
                blockSize[worstIdx] -= processSize[i];
            }
        }
        System.out.println("Worst Fit:");
        printAllocation(allocation, processSize);
    }

    // Utility function to print block allocation results
    static void printAllocation(int[] allocation, int[] processSize) {
        for (int i = 0; i < allocation.length; i++) {
            if (allocation[i] != -1)
                System.out.println("Process " + (i + 1) + " of size " + processSize[i] +
                        " allocated at block " + (allocation[i] + 1));
            else
                System.out.println("Process " + (i + 1) + " of size " + processSize[i] +
                        " Not Allocated");
        }
        System.out.println();
    }
}
