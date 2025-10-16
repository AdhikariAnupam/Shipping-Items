// This class is used to handle reading data from input file and writing the results to output file.

import java.io.*;
import java.util.*;

public class FileManager {

    // method to read all items and capacity from input file
    public static List<Data_Fields> readInput(String fileName, int[] capacityHolder) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(fileName));

        // read first line (number of items and plane capacity)
        String[] first = br.readLine().split(" ");
        int numItems = Integer.parseInt(first[0]);
        int capacity = Integer.parseInt(first[1]);
        capacityHolder[0] = capacity; // store capacity in the array

        // list to store all items
        List<Data_Fields> items = new ArrayList<>();

        // read item info line by line
        for (int i = 0; i < numItems; i++) {
            String[] line = br.readLine().split(" ");
            String id = line[0];
            int weight = Integer.parseInt(line[1]);
            float price = Float.parseFloat(line[2]);
            items.add(new Data_Fields(id, weight, price));
        }

        br.close(); // close the file
        return items;
    }

    // method to write results to output file
    public static void writeOutput(String fileName, List<Data_Fields> plane, List<Data_Fields> truck) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));

        // calculate total price of plane items
        float totalValue = 0;
        for (Data_Fields d : plane) {
            totalValue += d.getPrice();
        }

        // write plane section
        bw.write("Plane " + plane.size() + " " + (int) totalValue);
        bw.newLine();
        for (Data_Fields d : plane) {
            bw.write(d.getItemId());
            bw.newLine();
        }

        bw.newLine();

        // write truck section
        bw.write("Trucked " + truck.size());
        bw.newLine();
        for (Data_Fields d : truck) {
            bw.write(d.getItemId());
            bw.newLine();
        }

        bw.close(); // close file
    }
}
