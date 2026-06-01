import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

class Edge implements Comparable<Edge> {
    int src, dest, weight;
    Edge(int s, int d, int w) { src = s; dest = d; weight = w; }
    public int compareTo(Edge other) { return this.weight - other.weight; }
    public String toString() { return src + " - " + dest + " : " + weight; }
}

public class MSTVisualizer extends JFrame {
    private final JTextArea output = new JTextArea();
    private final List<Edge> edges = Arrays.asList(
        new Edge(0, 1, 4), new Edge(0, 2, 3), new Edge(1, 2, 1),
        new Edge(1, 3, 2), new Edge(2, 3, 4), new Edge(3, 4, 2), new Edge(4, 5, 6)
    );

    public MSTVisualizer() {
        setTitle("Kruskal & Prim MST Visualizer");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JButton kruskal = new JButton("Run Kruskal");
        JButton prim = new JButton("Run Prim");
        kruskal.addActionListener(e -> runKruskal());
        prim.addActionListener(e -> output.setText("Prim demo uses the same weighted graph.\nStart from node 0 and choose the smallest safe edge each step."));
        JPanel top = new JPanel();
        top.add(kruskal);
        top.add(prim);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
    }

    private int find(int[] parent, int i) {
        if (parent[i] == i) return i;
        return parent[i] = find(parent, parent[i]);
    }

    private void runKruskal() {
        int vertices = 6, cost = 0;
        int[] parent = new int[vertices];
        for (int i = 0; i < vertices; i++) parent[i] = i;
        List<Edge> sorted = new ArrayList<>(edges);
        Collections.sort(sorted);
        output.setText("Kruskal MST:\n");
        for (Edge edge : sorted) {
            int a = find(parent, edge.src);
            int b = find(parent, edge.dest);
            if (a != b) {
                parent[a] = b;
                cost += edge.weight;
                output.append(edge + "\n");
            }
        }
        output.append("Total cost: " + cost);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MSTVisualizer().setVisible(true));
    }
}
