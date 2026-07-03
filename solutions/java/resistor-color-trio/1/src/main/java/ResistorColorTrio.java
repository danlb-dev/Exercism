import java.util.Map;
import java.util.HashMap;

class ResistorColorTrio {
    private final static Map<String, Integer> mapOfValuesByBand = new HashMap<>(Map.of(
            "black", 0,
            "brown", 1,
            "red", 2,
            "orange", 3,
            "yellow", 4,
            "green", 5,
            "blue", 6,
            "violet", 7,
            "grey", 8,
            "white", 9
    ));

    private static final Map<String, Integer> mapOfZerosByPrefix = new HashMap<>(Map.ofEntries(
            Map.entry("quetta", 30),
            Map.entry("ronna", 27),
            Map.entry("yotta", 24),
            Map.entry("zetta", 21),
            Map.entry("exa", 18),
            Map.entry("peta", 15),
            Map.entry("tera", 12),
            Map.entry("giga", 9),
            Map.entry("mega", 6),
            Map.entry("kilo", 3),
            Map.entry("hecto", 2),
            Map.entry("deca", 1),
            Map.entry("", 0)
    ));

    public String label(String[] colors) {
        String firstNumber = Integer.toString(mapOfValuesByBand.get(colors[0]));
        String secondNumber = Integer.toString(mapOfValuesByBand.get(colors[1]));
        String preLabel = (!firstNumber.equals("0") ? firstNumber : "") + secondNumber;
        if(preLabel.equals("0")) return "0 ohms";

        int zerosToBeAdded = mapOfValuesByBand.get(colors[2]);

        if(secondNumber.equals("0")){
            preLabel = firstNumber;
            zerosToBeAdded += 1;
        }

        String prefix = this.getPrefix(zerosToBeAdded);
        int zerosByPrefix = mapOfZerosByPrefix.get(prefix);

        //updates the amount of zeros to be added
        zerosToBeAdded = zerosToBeAdded - zerosByPrefix;

        //get final label
        String complement = zerosToBeAdded > 0 ? "0".repeat(zerosToBeAdded): "";
        String lab = preLabel + complement + " " + prefix + "ohms";

        return lab;
    }

    private String getPrefix(int amountOfZeros){
        String prefix = null;

        if(amountOfZeros < 3){
            prefix = "";
        }
        else if(amountOfZeros < 6){
            prefix = "kilo";
        }
        else if(amountOfZeros < 9){
            prefix = "mega";
        }
        else if(amountOfZeros < 12){
            prefix = "giga";
        }
        else if(amountOfZeros < 15){
            prefix = "tera";
        }
        else if(amountOfZeros < 18){
            prefix = "peta";
        }
        else if(amountOfZeros < 21){
            prefix = "exa";
        }
        else if(amountOfZeros < 24){
            prefix = "zetta";
        }
        else if(amountOfZeros < 27){
            prefix = "yotta";
        }
        else if(amountOfZeros < 30){
            prefix = "ronna";
        }
        else{
            prefix = "quetta";
        }

        return prefix;
    }
}