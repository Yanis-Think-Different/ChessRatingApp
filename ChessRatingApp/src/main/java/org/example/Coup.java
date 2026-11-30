package org.example;

import com.github.bhlangonijr.chesslib.Side;

import java.util.Objects;
import java.util.regex.Pattern;


public record Coup(int numeroCoup, String SAN,String UCI, String FENAvantCoup, String FENApresCoup, Side color){
    
    private static final Pattern PATTERN_UCI = Pattern.compile("^[a-h][1-8][a-h][1-8][qrbn]?$");
    private static final Pattern PATTERN_FEN = Pattern.compile("^([rnbqkpRNBQKP1-8]+/){7}[rnbqkpRNBQKP1-8]+\\s[wb]\\s(-|K?Q?k?q?)\\s(-|[a-h][1-8])\\s\\d+\\s\\d+$");
    private static final Pattern PATTERN_SAN = Pattern.compile("^([KQRBN]?[a-h]?[1-8]?x?[a-h][1-8](=[QRBN])?[+#]?|O-O(-O)?)$");
    
    public Coup{
        if (numeroCoup < 0)
            throw new IllegalArgumentException();
        Objects.requireNonNull(SAN);
        if(!PATTERN_SAN.matcher(SAN).matches())
            throw new IllegalArgumentException();
        Objects.requireNonNull(UCI);
        if(!PATTERN_UCI.matcher(UCI).matches())
            throw new IllegalArgumentException();
        Objects.requireNonNull(FENAvantCoup);
        if(!PATTERN_FEN.matcher(FENAvantCoup).matches())
            throw new IllegalArgumentException();
        Objects.requireNonNull(FENApresCoup);
        if(!PATTERN_FEN.matcher(FENApresCoup).matches())
            throw new IllegalArgumentException();
        Objects.requireNonNull(color);
    }
}