import java.util.ArrayList;

public class Vaaliliitto {
    private String tunnus;
    private ArrayList<Ehdokas> ehdokkaat;

    public Vaaliliitto(String tunnus, ArrayList<Ehdokas> ehdokkaat) {

        this.tunnus = tunnus;
        this.ehdokkaat = ehdokkaat;
    }
    
    public String getTunnus() {
        return tunnus;
    }
    public ArrayList<Ehdokas> getEhdokkaat() {
        return ehdokkaat;
    }

    public void vertailuLuku() {
        SortEhdokkaat se = new SortEhdokkaat();
        int totVotes = ehdokkaat.stream()
                    .mapToInt(e -> e.getAanimaara())
                    .sum();
        se.sortAanimaara(ehdokkaat);
        for (int i = 0; i < ehdokkaat.size(); i++) {
            double vL = totVotes/(i + 1);
            ehdokkaat.get(i).setVertailuluku(vL);
        }

    }

    @Override
    public String toString() {
        return String.format("Ehdokas etunimi: %-14s sukunimi: %-24s puolue: %-8s aanimaara: %-6d vertailuluku: %-6.1f",
        tunnus, ehdokkaat);
    }
    
}
