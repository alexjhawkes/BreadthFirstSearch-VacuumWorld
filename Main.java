import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> explored = new ArrayList<Integer>();
        ArrayList<Integer> frontier = new ArrayList<Integer>();
        frontier.add(1);
        System.out.println("Initial frontier: " + frontier);

        // Each row = one state's neighbours [left, right, suck]
        int[][] neighbours = {
                {},           // index 0 unused (states start at 1)
                {1, 2, 3},    // state 1
                {1, 2, 6},    // state 2
                {3, 4, 3},    // state 3
                {3, 4, 8},    // state 4
                {5, 6, 7},    // state 5
                {5, 6, 6},    // state 6
                {7, 8, 7},    // state 7
                {7, 8, 7}     // state 8
        };


        while (frontier.size() > 0) {
            int node = frontier.get(0);   // take from the FRONT (FIFO)
            frontier.remove(0);

            System.out.println("Expanding: " + node);

            // is it a goal?
            if (node == 7 || node == 8) {
                System.out.println("Goal found: " + node);
                break;
            }

            // add to explored
            explored.add(node);

            // look up neighbours and add unseen ones to frontier
            for (int child : neighbours[node]) {
                if (!explored.contains(child) && !frontier.contains(child)) {
                    frontier.add(child);  // add to the BACK
                }
            }
        }

        System.out.println("State 1 neighbours: " + Arrays.toString(neighbours[1]));
    }
}