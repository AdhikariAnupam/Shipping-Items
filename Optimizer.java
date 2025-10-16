// This class performs the optimization part using Dynamic Programming (0/1 Knapsack).
// It helps decide which items should go on the plane for maximum profit.

import java.util.*;

public class Optimizer {

    // Method to choose which items should be loaded onto the plane
    public static List<Data_Fields> chooseItems(List<Data_Fields> items, int capacity) {

        int n = items.size(); // number of items
        float[][] dp = new float[n + 1][capacity + 1]; // DP table to store best value at each step

        // Fill the DP table
        for (int i = 1; i <= n; i++) {
            Data_Fields item = items.get(i - 1);
            for (int w = 1; w <= capacity; w++) {
                // if item can fit, check if including it gives better value
                if (item.getWeight() <= w) {
                    float include = item.getPrice() + dp[i - 1][w - item.getWeight()];
                    float exclude = dp[i - 1][w];
                    dp[i][w] = Math.max(include, exclude);
                } else {
                    // if item can't fit, just take previous best
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Backtrack to find which items were chosen
        List<Data_Fields> selected = new ArrayList<>();
        int w = capacity;

        for (int i = n; i > 0 && w > 0; i--) {
            Data_Fields item = items.get(i - 1);

            // check if including the item gives same value as dp[i][w]
            if (item.getWeight() <= w) {
                float include = item.getPrice() + dp[i - 1][w - item.getWeight()];
                float exclude = dp[i - 1][w];
                if (dp[i][w] == include) {
                    selected.add(item);
                    w -= item.getWeight(); // reduce remaining capacity
                }
            }
        }

        // reverse to maintain the same order as input
        Collections.reverse(selected);
        return selected;
    }
}
