import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Datenmodell fuer ein Gericht aus der Datei `gerichte.json`.
 */
public class Gericht {
    // Wird direkt aus dem JSON Feld "id" gelesen.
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

    // Leerer Konstruktor fuer Jackson (Deserialisierung).
    public Gericht() {
    }

    /**
     * Baut eine gut lesbare Textdarstellung fuer die Terminalausgabe.
     */
    @Override
    public String toString() {
        // Listen werden ohne eckige Klammern als CSV-Text formatiert.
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

    /**
     * Formatiert eine String-Liste als kommagetrennten Text.
     */
    private static String formatListe(List<String> liste) {
        if (liste == null || liste.isEmpty()) {
            return "-";
        }
        return String.join(", ", liste);
    }
}
