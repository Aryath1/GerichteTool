import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();

        // Anzahl der Tage, fuer die Gerichte ausgewaehlt werden sollen.
        int anzahlTage = 2;

        loadJson(objectMapper, anzahlTage);
    }

    private static void loadJson(ObjectMapper objectMapper, int anzahlTage) {
        try (InputStream inputStream = Main.class.getResourceAsStream("/gerichte.json")) {
            if (inputStream == null) {
                throw new IllegalStateException("Die Datei gerichte.json wurde in src/main/resources nicht gefunden.");
            }

            selectionLogic(objectMapper, anzahlTage, inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Fehler beim Laden der JSON-Datei.", e);
        }
    }

    private static void selectionLogic(ObjectMapper objectMapper, int anzahlTage, InputStream inputStream) throws IOException {
        List<Gericht> alleGerichte = ladeGerichte(objectMapper, inputStream);
        int anzahlGerichte = alleGerichte.size();
        System.out.println("Geladene Gerichte gesamt: " + anzahlGerichte);

        if (anzahlTage <= 0) {
            System.out.println("Fehler: Die Anzahl der Tage muss groesser als 0 sein.");
            return;
        }

        if (anzahlTage > anzahlGerichte) {
            System.out.println("Fehler: Es wurden " + anzahlTage + " Tage angefragt, aber nur " + anzahlGerichte + " Gerichte gefunden.");
            return;
        }

        List<Gericht> auswahl = waehleZufaelligeGerichte(alleGerichte, anzahlTage, new Random());
        System.out.println("Ausgewaehlte Tage: " + auswahl.size());

        String ausgabe = erstelleAusgabe(auswahl);
        System.out.println(ausgabe);
    }

    private static List<Gericht> ladeGerichte(ObjectMapper objectMapper, InputStream inputStream) throws IOException {
        JsonNode root = objectMapper.readTree(inputStream);
        return objectMapper.convertValue(root.get("Gerichte"), new TypeReference<>() {});
    }

    private static List<Gericht> waehleZufaelligeGerichte(List<Gericht> gerichte, int anzahlTage, Random random) {
        if (anzahlTage <= 0 || gerichte == null || gerichte.isEmpty()) {
            return List.of();
        }

        if (anzahlTage > gerichte.size()) {
            throw new IllegalArgumentException("anzahlTage darf nicht groesser als die Anzahl der Gerichte sein.");
        }

        List<Gericht> kopie = new ArrayList<>(gerichte);
        Collections.shuffle(kopie, random);

        return new ArrayList<>(kopie.subList(0, anzahlTage));
    }

    private static String erstelleAusgabe(List<Gericht> gerichte) {
        return gerichte.isEmpty()
                ? "Keine Gerichte vorhanden"
                : gerichte.stream()
                .map(Gericht::toString)
                .collect(Collectors.joining(",\n\n"));
    }
}