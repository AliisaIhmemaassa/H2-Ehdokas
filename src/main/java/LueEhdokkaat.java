import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class LueEhdokkaat {
    public ArrayList<Ehdokas> LueTiedosto(String file) {
        ArrayList<Ehdokas> ehdokkaat = new ArrayList<>();
        int refE = 0; int refS = 1; String lineSplit = "[\\s]+";
        if (file.contains("vaalit")) {refE = 1; refS = 0; lineSplit = ",";}
        final int FrefE = refE;
        final int FrefS = refS;
        final String FlineSplit = lineSplit;
        try {
            Files.lines(Paths.get(file))
                .map(line -> line.split(FlineSplit))
                .map(parts -> new Ehdokas(parts[FrefE].trim(),parts[FrefS].trim(),parts[2].trim(),Integer.parseInt(parts[3].trim())))
                .forEach(ehdokas -> ehdokkaat.add(ehdokas));
                System.out.println("Ehdokkaat luettu tiedostosta\n\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ehdokkaat;
    }
}
