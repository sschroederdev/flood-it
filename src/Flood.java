// Imports for the parameters of flood

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.*;


public class Flood {

    // Students implement this flood function.
    // Time complexity 0(n^2)
    public static void flood1(WaterColor color,
                             LinkedList<Coord> flooded_list,
                             Tile[][] tiles,
                             Integer board_size) {
        for (int i = 0; i < flooded_list.size(); i++) {
            Coord current = flooded_list.get(i);
            for (Coord neighbor : current.neighbors(board_size)) {
                if (tiles[neighbor.getY()][neighbor.getX()].getColor() == color && neighbor.onBoard(board_size)) {
                    tiles[neighbor.getY()][neighbor.getX()].setColor(color);
                    if (!flooded_list.contains(neighbor)) {
                        flooded_list.add(neighbor);
                    }
                }
            }
        }
    }
    // Time complexity O(n)
    public static void flood(WaterColor color, LinkedList<Coord> flooded_list, Tile[][] tiles, Integer board_size) {
        LinkedList<Coord> unvisited = new LinkedList<>(); // O(1) - LinkedList initialization
        HashSet<Coord> visited = new HashSet<>(); // O(1) - HashSet initialization

        for (Coord coordinate : flooded_list) { // O(n) - Iterating over 'flooded_list'
            visited.add(coordinate); // O(1) on average - HashSet add operation
            unvisited.addAll(coordinate.neighbors(board_size)); // O(k) - Adding neighbors, where k is the number of neighbors (depends on the 'neighbors' method implementation)
        }

        while (!unvisited.isEmpty()) { // O(m) - While loop runs for each element in 'unvisited', let m be the total number of elements that will be added to 'unvisited'
            Coord current = unvisited.poll(); // O(1) - LinkedList poll operation
            if (visited.contains(current) || !tiles[current.getY()][current.getX()].getColor().equals(color)) {
                continue; // O(1) on average for HashSet contains, and O(1) for getColor and equals check
            }
            if (!flooded_list.contains(current)) { // O(n) - Checking if 'flooded_list' contains 'current'
                flooded_list.add(current); // O(1) - Adding to LinkedList
                visited.add(current); // O(1) on average - Adding to HashSet
            }
            unvisited.addAll(current.neighbors(board_size)); // O(k) - Adding neighbors, where k is the number of neighbors
        }
    }

}