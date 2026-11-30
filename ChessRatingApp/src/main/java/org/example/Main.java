package org.example;

import javax.swing.*;
import java.awt.*;

public class Main {
    
    public static void main(String[] args) {
        // Lancement de l'interface dans le thread dédié (comme en cours)
        SwingUtilities.invokeLater(Main::creerInterface);
    }
    
    private static void creerInterface() {
        var frame = new JFrame("Analyseur PGN");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout(10, 10));
        
        var panelHaut = new JPanel(new BorderLayout(5, 5));
        panelHaut.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10)); // Marges
        
        var zonePgn = new JTextArea();
        zonePgn.setFont(new Font("Monospaced", Font.PLAIN, 12));
        var scrollPgn = new JScrollPane(zonePgn);
        scrollPgn.setBorder(BorderFactory.createTitledBorder("Collez votre PGN ici"));
        
        var boutonAnalyser = new JButton("Analyser la partie");
        boutonAnalyser.addActionListener(e -> {
            String pgn = zonePgn.getText();
            if (pgn.isBlank()) {
                JOptionPane.showMessageDialog(frame, "Le PGN est vide !", "Erreur", JOptionPane.WARNING_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(frame, "PGN reçu !\nTaille : " + pgn.length() + " caractères.");
        });
        
        panelHaut.add(scrollPgn, BorderLayout.CENTER);
        panelHaut.add(boutonAnalyser, BorderLayout.SOUTH);
        
        var zoneResultats = new JTextArea();
        zoneResultats.setEditable(false);
        zoneResultats.setFont(new Font("Monospaced", Font.PLAIN, 14));
        var scrollResultats = new JScrollPane(zoneResultats);
        scrollResultats.setBorder(BorderFactory.createTitledBorder("Résultats de l'analyse"));
        
        var splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelHaut, scrollResultats);
        splitPane.setDividerLocation(300);
        splitPane.setResizeWeight(0.3);
        
        frame.add(splitPane, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
