
package basics.hashing;

public class secondhigestelement {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 2, 3, 1, 2, 4, 1 };

        int max = 0;

        // Find maximum element
        for (int x : arr) {
            max = Math.max(max, x);
        }

        // Hash / frequency array
        int[] hash = new int[max + 1];

        // Pre-storing
        for (int x : arr) {
            hash[x]++;
        }

        // Fetching
        int highest = -1;
        int secondHighest = -1;

        int maxFreq = 0;
        int secondMaxFreq = 0;

        for (int i = 0; i <= max; i++) {

            if (hash[i] > maxFreq) {
                secondMaxFreq = maxFreq;
                secondHighest = highest;

                maxFreq = hash[i];
                highest = i;
            } else if (hash[i] < maxFreq && hash[i] > secondMaxFreq) {
                secondMaxFreq = hash[i];
                secondHighest = i;
            }
        }

        System.out.println("Second Highest occurring element: " + secondHighest);
        System.out.println("Frequency: " + secondMaxFreq);
    }
}
