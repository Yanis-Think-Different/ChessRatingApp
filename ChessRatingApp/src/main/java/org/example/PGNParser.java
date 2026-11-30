package org.example;

import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.Side;
import com.github.bhlangonijr.chesslib.game.Game;
import com.github.bhlangonijr.chesslib.move.Move;
import com.github.bhlangonijr.chesslib.pgn.PgnIterator;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PGNParser {
    
    Board chessTable = new Board();
    
    public List<Coup> extraction(String txt) throws Exception{
        List<Coup> coups = new ArrayList<>();
        var lines = Arrays.asList(txt.split("\\r?\\n")).iterator();
        
        try (PgnIterator games = new PgnIterator(lines)){
            for(Game game : games){
                chessTable.loadFromFen("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                
                var listMove = game.getHalfMoves();
                var listSan = listMove.toSanArray();
                
                for(int i = 0; i < listMove.size(); i++){
                    String FENAvant = chessTable.getFen();
                    Side color = chessTable.getSideToMove();
                    String UCI = listMove.get(i).toString();
                    String SAN = listSan[i];
                    
                    chessTable.doMove(listMove.get(i));
                    
                    String FENApres = chessTable.getFen();
                    
                    coups.add(new Coup(i+1, SAN, UCI, FENAvant, FENApres, color));
                }
            }
            return List.copyOf(coups);
        }
    }
}
