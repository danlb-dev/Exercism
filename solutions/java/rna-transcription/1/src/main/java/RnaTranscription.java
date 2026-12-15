import java.util.HashMap;
import java.util.Map;

public class RnaTranscription {
    private static final HashMap<Character, Character> dnaToRnaMap = new HashMap<>(Map.of(
        'G', 'C',
        'C', 'G',
        'T', 'A',
        'A', 'U'
    ));

    public String transcribe(String dnaStrand) {
        String rnaStrand = "";
        for(int i = 0; i < dnaStrand.length(); i++){
            char rnaString = dnaStrand.charAt(i);
            rnaStrand += this.dnaToRnaMap.get(rnaString);
        }
        return rnaStrand;
    };
}