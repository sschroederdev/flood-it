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

        // Then check the neighbors of the flooded list.
        // If they are the same color as the flooded list, add them to the flooded list.
        // TODO: Need a helper function that gets the neighbors.
        
    }

    // returns next neighbors of flooded list
    public static LinkedList<Coord> getNeighbors(Coord coord, Integer board_size){
        LinkedList<Coord> neighbors = new LinkedList<Coord>();
        Coord rightCord = new Coord(coord.getX()+1,coord.getY());
        Coord leftCord = new Coord(coord.getX()-1,coord.getY());
        Coord upCord = new Coord(coord.getX(),coord.getY()+1);
        Coord downCord = new Coord(coord.getX(),coord.getY()-1);
        if(rightCord.onBoard(board_size)){
            neighbors.add(rightCord);
        }
        if(leftCord.onBoard(board_size)){
            neighbors.add(leftCord);
        }
        if(upCord.onBoard(board_size)){
            neighbors.add(upCord);
        }
        if(downCord.onBoard(board_size)){
            neighbors.add(downCord);
        }
        return neighbors;
    }

}
