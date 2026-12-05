package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class MoteurEvaluation {
    
    private final Process process;
    private final BufferedReader reader;
    private final BufferedWriter writer;
    
    public MoteurEvaluation(String path) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(path.split(" "));
        pb.redirectErrorStream(true);
        process = pb.start();
        
        reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));
        
        envoyerCommande("uci");
        attendreJusqua("uciok");
        envoyerCommande("isready");
        attendreJusqua("readyok");
    }
    
    private void envoyerCommande(String commande) throws Exception {
        writer.write(commande + "\n");
        writer.flush();
    }
    
    private void attendreJusqua(String string) throws Exception {
        String ligne;
        while ((ligne = reader.readLine()) != null) {
            if (ligne.contains(string))
                break;
        }
    }
    
    public void fermer() throws Exception {
        envoyerCommande("quit");
        process.waitFor();
    }
    
    public double evaluer(String fen) throws Exception {
        envoyerCommande("position fen " + fen);
        envoyerCommande("go depth 10");
        
        double score = 0.0;
        String ligne;
        
        while ((ligne = reader.readLine()) != null) {
            if (ligne.startsWith("info") && ligne.contains(" score cp ")) {
                String[] parts = ligne.split(" score cp ");
                String[] scoreParts = parts[1].split(" ");
                score = Double.parseDouble(scoreParts[0]);
            }
            else if (ligne.startsWith("info") && ligne.contains(" score mate ")) {
                String[] parts = ligne.split(" score mate ");
                String[] mateParts = parts[1].split(" ");
                int coupsAvantMat = Integer.parseInt(mateParts[0]);
                score = coupsAvantMat > 0 ? 10000 - coupsAvantMat : -10000 - coupsAvantMat;
            }
            else if (ligne.startsWith("bestmove")) {
                break;
            }
        }
        
        if (fen.contains(" b ")) {
            score = -score;
        }
        
        return score;
    }
}
