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
    public static void flood1(WaterColor color, LinkedList<Coord> flooded_list, Tile[][] tiles, Integer board_size) {
        // YOUR CODE

        // First change the color of the flooded list.
        for (Coord coord : flooded_list) {
            tiles[coord.getX()][coord.getY()].setColor(color);
        }
        List<Coord> adjacentCoords = getAdjacentCoords(flooded_list, board_size);
        // check if adjacentCoords is empty
        if (adjacentCoords.isEmpty()) return;

        // check to see if colors of adjacent list and flooded list are the same (This should just be the color watercolor). If so, add to flooded list.
        // dont need to check duplicates because adjacent list already does that.
        for (Coord adjCoord : adjacentCoords){
            if(tiles[adjCoord.getX()][adjCoord.getY()].getColor().equals(color)){
                // add adjacent coord to flooded list and set its color to the color of the flooded list.
                flooded_list.add(adjCoord);
                tiles[adjCoord.getX()][adjCoord.getY()].setColor(color);
            }
        }
        
    }

    // DONE (check) O(n) time
    // returns the tiles that are adjacent to the flooded list.
    // doesn't look at the color yet.

    private static List<Coord> getAdjacentCoords(LinkedList<Coord> flooded_list, int board_size) {
        // note: set doesnt contain duplicates
        Set<Coord> adjacentCoordsSet = new HashSet<>();
        
        // checks the bounds for each adjacent coord to the flooded list and adds them to the set of adjacent coords.
        for (Coord coord : flooded_list) {
            // Left
            if (coord.left().getX() > 0) adjacentCoordsSet.add(new Coord(coord.getX() - 1, coord.getY()));
            // Up
            if (coord.up().getY() > 0) adjacentCoordsSet.add(new Coord(coord.getX(), coord.getY() - 1));
            // Right
            if (coord.right().getX() < board_size - 1) adjacentCoordsSet.add(new Coord(coord.getX() + 1, coord.getY()));
            // Down
            if (coord.down().getY() < board_size - 1) adjacentCoordsSet.add(new Coord(coord.getX(), coord.getY() + 1));
        }
        
        // Remove the adjacent coords that are already in the flooded list
        adjacentCoordsSet.removeAll(flooded_list);

        return new LinkedList<>(adjacentCoordsSet);
    }

}
