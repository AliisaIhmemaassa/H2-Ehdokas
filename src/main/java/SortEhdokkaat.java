import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


public class SortEhdokkaat {

    public void sortPuolue(ArrayList<Ehdokas> e) {
        e.sort(Comparator.comparing(Ehdokas::getPuolue)
                        .thenComparing(Ehdokas::getSukunimi));
    }
    public void sortAanimaara(ArrayList<Ehdokas> e) {
        e.sort(Comparator.comparing(Ehdokas::getAanimaara).reversed()
                        .thenComparing(Ehdokas::getSukunimi));
    }
    public void sortVertailuluku(ArrayList<Ehdokas> e) {
        e.sort(Comparator.comparing(Ehdokas::getVertailuluku).reversed()
                        .thenComparing(Ehdokas::getSukunimi));
    }

    public void printEhdokkaat(ArrayList<Ehdokas> e) {
        e.stream()
        .limit(51)
        .forEach(eh -> System.out.println(eh));
    }
    public void printPuolueet(HashMap<String,Vaaliliitto> map) {

        for (HashMap.Entry<String, Vaaliliitto> entry : map.entrySet()) {
            String puolue = entry.getKey();
            Vaaliliitto vaaliliitto = entry.getValue();
            System.out.println(puolue + " Ehdokkaat:");
            vaaliliitto.getEhdokkaat().stream()
                .sorted(Comparator.comparingInt(Ehdokas::getAanimaara).reversed())
                .limit(6)
                .forEach(e -> System.out.println(e));
            System.out.println("\n");
        }
    }
    public void printPuolueetOrdered(HashMap<String, Vaaliliitto> map) {
        map.entrySet().stream()
            .sorted(Comparator.comparingInt(
                    (Map.Entry<String, Vaaliliitto> e) -> e.getValue().getEhdokkaat().size())
                .reversed())
            .forEach(entry -> {
                System.out.println(entry.getKey() + " Ehdokkaat:");
                entry.getValue().getEhdokkaat().stream()
                    .sorted(Comparator.comparingInt(Ehdokas::getAanimaara).reversed())
                    .limit(3)
                    .forEach(System.out::println);
                System.out.println("\n");
            });
    }


    public HashMap<String,Vaaliliitto> makePuolueet(ArrayList<Ehdokas> ehdokkaat) {
        HashMap<String,Vaaliliitto> puolueet = new HashMap<>();
        ArrayList<String> distPuol = 
        ehdokkaat.stream()
            .map(e -> e.getPuolue())
            .distinct()
            .collect(Collectors.toCollection(ArrayList<String>::new));
        
        for (String p : distPuol) {
            ArrayList<Ehdokas> pe = new ArrayList<>();
            for (Ehdokas e : ehdokkaat) {
                if (e.getPuolue().equals(p)) {pe.add(e);}
            }
            Vaaliliitto vLiitto = new Vaaliliitto(p, pe);
            puolueet.put(p, vLiitto);
        }
        return puolueet;
    }

    public static void main(String[] args) {
        SortEhdokkaat se = new SortEhdokkaat();
        LueEhdokkaat lueEhdokkaat = new LueEhdokkaat();

        java.io.File f = new java.io.File("src/main/resources/vaalit.txt");
        System.out.println(f.getAbsolutePath());
        System.out.println(f.exists());

        ArrayList<Ehdokas> ehdokkaat = lueEhdokkaat.LueTiedosto("src\\resources\\vaalit.txt");
        if (ehdokkaat.isEmpty()) {System.out.println("Ehdokkaita ei löytynyt");}
        else {
            HashMap<String,Vaaliliitto> puolueet = se.makePuolueet(ehdokkaat);

            for (Vaaliliitto vl : puolueet.values()) {
                vl.vertailuLuku();
            }
            ehdokkaat.clear();
            for (Vaaliliitto vl : puolueet.values()) {
                ehdokkaat.addAll(vl.getEhdokkaat());
            }
            se.sortVertailuluku(ehdokkaat);


            se.printPuolueetOrdered(puolueet);
            se.printEhdokkaat(ehdokkaat);
        }

        try {
            new SaveToJson().saveToJsonEhdokas(ehdokkaat);
            System.out.println("Tallennus onnistui.");
        } catch (IOException e) {
            System.out.println("Tallennus epäonnistui: " + e.getMessage());
        }
    }
}
