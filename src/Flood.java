// Imports for the parameters of flood

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.*;


public class Flood {

    // Students implement this flood function.
    public static void flood1(WaterColor color,
                              LinkedList<Coord> flooded_list,
                              Tile[][] tiles,
                              Integer board_size) {

         for(int b = 0; b < flooded_list.size();b++){
           System.out.println("flooded_list tile " + b + ": " + flooded_list.get(b));
        }
       //  for(int k = 0;k < tiles.length;k++){
       //      for(int r = 0; r < tiles[0].length;r++) {
        //         System.out.println("tiles list " + k + ": " + tiles[k][r]);
       //      }
       //  }
        for(int i = 0; i < flooded_list.size()-1; i++){
            System.out.println("current flooded_tile: " + flooded_list.get(i));
            List<Coord> neighbors = flooded_list.get(i).neighbors(board_size);
         //   System.out.println("Coord to the right: " + rightCord);
            for(int g = 0; g < neighbors.size()-1; g++){
                Coord currentNeighborCoord = neighbors.get(g);
                if(currentNeighborCoord.onBoard(board_size)) {
                    WaterColor tileColor = color;
                    for(int k = 0;k < tiles.length;k++){
                        for(int r = 0; r < tiles[0].length;r++) {
                            if(currentNeighborCoord.equals(tiles[k][r].getCoord())){
                                System.out.println("neighbor tile : " + currentNeighborCoord + "tile: " + tiles[k][r]);
                                tileColor = tiles[k][r].getColor();
                            }
                        }
                    }

                     System.out.println("neighbor " + g + ": " + neighbors.get(g));
                       if(tileColor.equals(color)) {
                           if(!inFloodList(currentNeighborCoord,flooded_list)){
                               flooded_list.add(neighbors.get(g));
                               System.out.println("tile added to flooded_list: " + neighbors.get(g));
                           }else{
                               System.out.println("tile already added to list");
                           }


                       }
               }
            }
        }
    }
    public static boolean inFloodList(Coord coord, LinkedList<Coord> flooded_list){
        for(int i = 0; i < flooded_list.size(); i++){
            if(flooded_list.get(i).equals(coord)){
                return true;
            }
        }
        return false;
    }


    // An alternative implementation goes here.

    // TODO 
    public static void flood(WaterColor color, LinkedList<Coord> flooded_list, Tile[][] tiles, Integer board_size) {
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


    //GETADJACENT METHOD
    private static List<Coord> getAdjacentCoords(LinkedList<Coord> flooded_list, int board_size, Tile[][] tiles, WaterColor color){
        // note: set doesn't contain duplicates
        Set<Coord> adjacentCoordsSet = new HashSet<>();        
        for (Coord coord : flooded_list) {
            // If the adjacent coord to the left is in bounds and the color matches, add it to the set
            if (coord.left().getX() >= 0 && tiles[coord.left().getX()][coord.left().getY()].getColor() == color && !flooded_list.contains(coord.left())) {
                adjacentCoordsSet.add(coord.left());
                tiles[coord.left().getX()][coord.left().getY()].setColor(color);
                flooded_list.add(coord.left());
                getAdjacentCoords(flooded_list, board_size, tiles, color);
            }
            // If the adjacent coord above is in bounds and the color matches, add it to the set
            if (coord.up().getY() >= 0 && tiles[coord.up().getX()][coord.up().getY()].getColor() == color && !flooded_list.contains(coord.up())) {
                adjacentCoordsSet.add(coord.up());
                tiles[coord.up().getX()][coord.up().getY()].setColor(color);
                flooded_list.add(coord.up());
                getAdjacentCoords(flooded_list, board_size, tiles, color);
            }
            // If the adjacent coord to the right is in bounds and the color matches, add it to the set
            if (coord.right().getX() < board_size && tiles[coord.right().getX()][coord.right().getY()].getColor() == color && !flooded_list.contains(coord.right())) {
                adjacentCoordsSet.add(coord.right());
                tiles[coord.right().getX()][coord.right().getY()].setColor(color);
                flooded_list.add(coord.right());
                getAdjacentCoords(flooded_list, board_size, tiles, color);
            }
            // If the adjacent coord below is in bounds and the color matches, add it to the set
            if (coord.down().getY() < board_size && tiles[coord.down().getX()][coord.down().getY()].getColor() == color && !flooded_list.contains(coord.down())) {
                adjacentCoordsSet.add(coord.down());
                tiles[coord.down().getX()][coord.down().getY()].setColor(color);
                flooded_list.add(coord.down());
                getAdjacentCoords(flooded_list, board_size, tiles, color);
            }
        }

        // Remove the adjacent coords that are already in the flooded list
        adjacentCoordsSet.removeAll(flooded_list);
        return new LinkedList<>(adjacentCoordsSet);
    }
}