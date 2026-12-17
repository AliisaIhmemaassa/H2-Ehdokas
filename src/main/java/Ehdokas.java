public class Ehdokas {
    private String etunimi;
    private String sukunimi;
    private String puolue;
    private int aanimaara;
    private double vertailuluku;

    public Ehdokas(String etunimi, String sukunimi, String puolue, int aanimaara) {
        this.etunimi = etunimi;
        this.sukunimi = sukunimi;
        this.puolue = puolue;
        this.aanimaara = aanimaara;
    }

    public String getEtunimi() {
        return etunimi;
    }
    public String getSukunimi() {
        return sukunimi;
    }
    public String getPuolue() {
        return puolue;
    }
    public int getAanimaara() {
        return aanimaara;
    }
    public double getVertailuluku() {
        return vertailuluku;
    }

    public void setVertailuluku(double vertailuluku) {
        this.vertailuluku = vertailuluku;
    }

    @Override
    public String toString() {
        return String.format("Ehdokas etunimi: %-16s sukunimi: %-24s puolue: %-8s aanimaara: %-6d vertailuluku: %-6.1f",
        etunimi, sukunimi, puolue, aanimaara, vertailuluku);
    }
    
}