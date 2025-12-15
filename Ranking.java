import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Ranking {

    private final List<Entry> entries = new ArrayList<>();
    private final DefaultTableModel tableModel;
    private final JPanel panel;
    private final Path storageFile = Path.of("ranking.csv");

    public Ranking() {
        tableModel = new DefaultTableModel(new Object[]{"Nombre", "Puntaje"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(200, 300));

        panel = new JPanel(new BorderLayout(6,6));
        JLabel title = new JLabel("Ranking", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(title, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        loadFromFile();
    }

    public JPanel getPanel() {
        return panel;
    }

    public void addEntry(String nombre, int puntaje) {
        entries.add(new Entry(nombre, puntaje));
        ordenarPorPuntajeMergeSort(); // ORDENAMIENTO
        refreshTable();
        saveToFile();
    }

    public void clear() {
        entries.clear();
        tableModel.setRowCount(0);
        saveToFile();
    }

    private void loadFromFile() {
        try {
            if (!Files.exists(storageFile)) return;

            List<String> lines = Files.readAllLines(storageFile);
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String nombre = parts[0].trim();
                    int puntaje = Integer.parseInt(parts[1].trim());
                    entries.add(new Entry(nombre, puntaje));
                }
            }

            ordenarPorPuntajeMergeSort();
            refreshTable();

        } catch (Exception e) {
            System.err.println("No se pudo leer ranking: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try (var w = Files.newBufferedWriter(storageFile)) {
            for (Entry e : entries) {
                w.write(e.nombre + "," + e.puntaje);
                w.newLine();
            }
        } catch (Exception ex) {
            System.err.println("No se pudo guardar ranking: " + ex.getMessage());
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Entry e : entries) {
            tableModel.addRow(new Object[]{e.nombre, e.puntaje});
        }
    }

    // ====== MERGESORT (recursivo) ======
    private void ordenarPorPuntajeMergeSort() {
        if (entries.size() <= 1) return;
        List<Entry> sorted = mergeSort(new ArrayList<>(entries));
        entries.clear();
        entries.addAll(sorted);
    }

    private List<Entry> mergeSort(List<Entry> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        List<Entry> left  = mergeSort(new ArrayList<>(list.subList(0, mid)));
        List<Entry> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())));
        return merge(left, right);
    }

    private List<Entry> merge(List<Entry> a, List<Entry> b) {
        List<Entry> out = new ArrayList<>(a.size() + b.size());
        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {
            Entry ea = a.get(i), eb = b.get(j);

            // Puntaje DESC (mayor es mejor)
            if (ea.puntaje > eb.puntaje) out.add(a.get(i++));
            else if (ea.puntaje < eb.puntaje) out.add(b.get(j++));
            else {
                // Empate: nombre ASC
                if (ea.nombre.compareToIgnoreCase(eb.nombre) <= 0) out.add(a.get(i++));
                else out.add(b.get(j++));
            }
        }

        while (i < a.size()) out.add(a.get(i++));
        while (j < b.size()) out.add(b.get(j++));
        return out;
    }
    // ================================

    private static class Entry {
        String nombre;
        int puntaje;
        Entry(String n, int p) { nombre = n; puntaje = p; }
    }
}
