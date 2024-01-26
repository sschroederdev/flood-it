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
                if(neighbors.get(g).onBoard(board_size)) {
                    WaterColor tileColor = color;
                    for(int k = 0;k < tiles.length;k++){
                        for(int r = 0; r < tiles[0].length;r++) {
                            if(neighbors.get(g).equals(tiles[k][r].getCoord())){
                                tileColor = tiles[k][r].getColor();
                            }
                        }
                    }

                     System.out.println("neighbor " + g + ": " + neighbors.get(g));
                       if(tileColor.equals(color)) {
                           flooded_list.add(neighbors.get(g));
                           System.out.println("tile added to flooded_list: " + neighbors.get(g));
                           System.out.println("tile color: " + tileColor + " selected color: " + color);
                       }
               }
            }
        }
    }

    // An alternative implementation goes here.
    public static void flood1(WaterColor color,
                             LinkedList<Coord> flooded_list,
                             Tile[][] tiles,
                             Integer board_size) {
        // YOUR CODE
    }


}
