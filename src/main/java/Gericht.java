import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.stream.Collectors;

public class Gericht {
    public int id;
    public String name;

    @JsonProperty("Beschreibung")
    public String beschreibung;

    @JsonProperty("Zutaten")
    public List<String> zutaten;

    @JsonProperty("Zubereitung")
    public List<String> zubereitung;

    @JsonProperty("Dauer")
    public String dauer;

    public Gericht() {
    }

    @Override
    public String toString() {
        String zutatenText = formatListe(zutaten);
        String zubereitungText = formatListe(zubereitung);

        return "Gericht:\n" +
                "ID = " + id + '\n' +
                "Name = " + name + '\n' +
                "Beschreibung = " + beschreibung + '\n' +
                "Zutaten = " + zutatenText + '\n' +
                "Zubereitung = " + zubereitungText + '\n' +
                "Dauer = " + dauer;
    }

    private static String formatListe(List<String> liste) {
        if (liste == null || liste.isEmpty()) {
            return "-";
        }
        return liste.stream().collect(Collectors.joining(", "));
    }
}
