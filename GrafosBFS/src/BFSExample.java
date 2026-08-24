import java.util.*;

public class BFSExample {

    public static void main(String[] args) {

        // Representa o grafo usando uma lista de adjacência.
        // Cada chave representa um vértice e a lista contém seus vizinhos.
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", List.of("B", "C"));
        graph.put("B", List.of("D"));
        graph.put("C", List.of("E"));
        graph.put("D", List.of("F"));
        graph.put("E", List.of("F"));
        graph.put("F", List.of());

        // Busca o menor caminho entre A e F.
        System.out.println(shortestPath(graph, "A", "F"));
    }

    public static List<String> shortestPath(
            Map<String, List<String>> graph,
            String start,
            String target
    ) {

        /*
         * A Queue garante o comportamento FIFO.
         * Isso faz com que o BFS explore primeiro os nós
         * que estão mais próximos do ponto inicial.
         *
         * Cada elemento da fila representa um caminho completo.
         */
        Queue<List<String>> queue = new LinkedList<>();

        /*
         * Guarda os vértices que já foram visitados.
         * Isso evita visitar o mesmo nó várias vezes
         * e também impede loops infinitos em grafos com ciclos.
         */
        Set<String> visited = new HashSet<>();

        // O primeiro caminho contém apenas o nó inicial.
        queue.add(List.of(start));

        // Marca o nó inicial como visitado.
        visited.add(start);

        // Continua enquanto existirem caminhos para explorar.
        while (!queue.isEmpty()) {

            // Remove o primeiro caminho da fila.
            List<String> path = queue.poll();

            // O último elemento do caminho é o nó atual.
            String current = path.get(path.size() - 1);

            /*
             * Se chegamos ao destino, retornamos o caminho.
             *
             * Como o BFS percorre o grafo por níveis,
             * esse será um dos caminhos com menor número de arestas.
             */
            if (current.equals(target)) {
                return path;
            }

            /*
             * Percorre todos os vizinhos do nó atual.
             *
             * getOrDefault evita problemas caso o vértice
             * não exista no Map.
             */
            for (String neighbor :
                    graph.getOrDefault(current, List.of())) {

                // Só processa nós que ainda não foram visitados.
                if (!visited.contains(neighbor)) {

                    // Marca como visitado antes de adicionar à fila.
                    visited.add(neighbor);

                    /*
                     * Cria uma cópia do caminho atual.
                     *
                     * Não alteramos diretamente "path",
                     * pois outros caminhos podem partir dele.
                     */
                    List<String> newPath =
                            new ArrayList<>(path);

                    // Adiciona o vizinho ao novo caminho.
                    newPath.add(neighbor);

                    // Coloca o novo caminho no final da fila.
                    queue.add(newPath);
                }
            }
        }

        // Se a fila esvaziar, não existe caminho até o destino.
        return List.of();
    }
}