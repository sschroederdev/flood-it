// Imports for the parameters of flood

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.*;


public class Flood {

    // Students implement this flood function.
    public static void flood(WaterColor color,
                              LinkedList<Coord> flooded_list,
                              Tile[][] tiles,
                              Integer board_size) {
        for(int i = 0; i < flooded_list.size(); i++){
            Coord current = flooded_list.get(i);
            for(Coord neighbor : current.neighbors(board_size)){
                if(tiles[neighbor.getY()][neighbor.getX()].getColor() == color){
                    tiles[neighbor.getY()][neighbor.getX()].setColor(color);
                    if(!flooded_list.contains(neighbor)){
                        flooded_list.add(neighbor);
                    }
                }
            }
        }
    }

    public static void flood1(WaterColor color, LinkedList<Coord> flooded_list, Tile[][] tiles, Integer board_size) {
        Set<Coord> alreadyFlooded = new HashSet<>();
        for(int i = 0; i < flooded_list.size(); i++) {
            Coord current = flooded_list.get(i);
            alreadyFlooded.add(current); 
            for(Coord neighbor : current.neighbors(board_size)) {
                // Check if the neighbor tile is of the same color and not already flooded
                if (tiles[neighbor.getY()][neighbor.getX()].getColor() == color && !alreadyFlooded.contains(neighbor)) {
                    tiles[neighbor.getY()][neighbor.getX()].setColor(color);
                    flooded_list.add(neighbor); 
                    alreadyFlooded.add(neighbor); 
                }
            }
        }
    }
    
    
    // TODO 
    public static void flood2(WaterColor color, LinkedList<Coord> flooded_list, Tile[][] tiles, Integer board_size) {
        // YOUR CODE
        // // First change the color of the flooded list, only do this if the color of the flooded list is not the same as the color clicked.
        // Change the color of the flooded list
        if(tiles[0][0].getColor() == color){
            return;
        }         
        for(Coord coord:flooded_list){
            tiles[coord.getX()][coord.getY()].setColor(color);
        }
        // Then search through the flooded list and change the color of adjacent tiles
        Set<Coord> seen = new HashSet<>();
        for (Coord coord : flooded_list) {
            search(coord, tiles, seen, flooded_list, board_size, color);
        }
        // flooded_list.addAll(seen);
        // for(Coord coord:flooded_list){
        //     tiles[coord.getX()][coord.getY()].setColor(color);
        // }
    }
    
    // recursive depth first search, (not 100% working)
    private static void search(Coord coord, Tile[][] tiles, Set<Coord> seen,LinkedList<Coord> flooded_list, int board_size, WaterColor color) {
        if (!coord.onBoard(board_size) || seen.contains(coord) || flooded_list.contains(coord) || tiles[coord.getX()][coord.getY()].getColor() != color) {
            return; // already seen or color doesnt match
        }
        if(tiles[coord.getX()][coord.getY()].getColor() == color){
            // change the current tile
            seen.add(coord);
            tiles[coord.getX()][coord.getY()].setColor(color);
            flooded_list.add(coord);

            // Recursive calls for adjacent tiles
            search(coord.left(), tiles, seen, flooded_list, board_size, color);
            search(coord.up(), tiles, seen, flooded_list, board_size, color);
            search(coord.right(), tiles,seen, flooded_list, board_size, color);
            search(coord.down(), tiles,seen, flooded_list, board_size, color);
        }
    }
}