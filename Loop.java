public class Loop{
    public static void main(String[] args) {
        
        // 1. FOR LOOP
        System.out.println("--- Using For Loop ---");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. WHILE LOOP
        System.out.println("\n--- Using While Loop ---");
        int j = 1; 
        while (j <= 10) {
            System.out.print(j + " ");
            j++;
        }
        System.out.println();

        // 3. DO-WHILE LOOP
        System.out.println("\n--- Using Do-While Loop ---");
        int k = 1;
        do {
            System.out.print(k + " ");
            k++;
        } while (k <= 10);
        System.out.println();
    }
}
