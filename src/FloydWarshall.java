package src;

public class FloydWarshall {

    public static final int INF = 999999; // Representa infinito

    public static int[][] criarMatrizProximos(int[][] dist, int n) {
        int[][] proximos = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] != INF) {
                    proximos[i][j] = j;
                } else {
                    proximos[i][j] = -1;
                }
            }
        }

        return proximos;
    }

    public static void floydWarshall(int[][] dist, int[][] proximos, int n) {
        for (int k = 0; k < n; k++) {           // k → vértice intermediário
            for (int i = 0; i < n; i++) {       // i → origem
                for (int j = 0; j < n; j++) {   // j → destino

                    if (dist[i][k] != INF && dist[k][j] != INF
                            && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        proximos[i][j] = proximos[i][k];
                    }
                }
            }
        }
    }

    public static boolean temCicloNegativo(int[][] dist, int n) {
        for (int i = 0; i < n; i++) {
            if (dist[i][i] < 0) {
                return true;
            }
        }

        return false;
    }

    public static String reconstruirCaminho(int origem, int destino, int[][] proximos, String[] vertices) {
        if (origem == destino) {
            return vertices[origem];
        }

        if (proximos[origem][destino] == -1) {
            return "Nao existe caminho";
        }

        String caminho = vertices[origem];
        int atual = origem;

        while (atual != destino) {
            atual = proximos[atual][destino];
            caminho += " -> " + vertices[atual];
        }

        return caminho;
    }
}
