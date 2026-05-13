import src.ImpressaoMatriz;
import src.FloydWarshall;


public class Main {
     public static void main(String[] args) {

        String[] cidades = {
            "Teresina",
            "Parnaiba",
            "Picos",
            "Floriano",
            "Piripiri"
        };

        int n = cidades.length;

        // Matriz de adjacencia: distancias diretas entre cidades
        int[][] dist = {
            {0, 350, 310, FloydWarshall.INF, 165},
            {350, 0, FloydWarshall.INF, FloydWarshall.INF, 180},
            {310, FloydWarshall.INF, 0, 210, FloydWarshall.INF},
            {FloydWarshall.INF, FloydWarshall.INF, 210, 0, 390},
            {165, 180, FloydWarshall.INF, 390, 0}
        };

        System.out.println("Matriz inicial de distancias:");
        ImpressaoMatriz.imprimirMatriz(dist, cidades);

        int[][] proximos = FloydWarshall.criarMatrizProximos(dist, n);

        // Executa o algoritmo
        FloydWarshall.floydWarshall(dist, proximos, n);

        // Imprime resultado final
        System.out.println("\nMenores distancias entre todos os pares:");
        ImpressaoMatriz.imprimirMatriz(dist, cidades);

        if (FloydWarshall.temCicloNegativo(dist, n)) {
            System.out.println("\nO grafo possui ciclo negativo.");
        } else {
            System.out.println("\nO grafo nao possui ciclo negativo.");
        }

        int origem = 1;  // Parnaiba
        int destino = 3; // Floriano

        System.out.println("\nExemplo de rota:");
        System.out.println("Origem: " + cidades[origem]);
        System.out.println("Destino: " + cidades[destino]);

        if (dist[origem][destino] == FloydWarshall.INF) {
            System.out.println("Distancia minima: nao existe caminho");
        } else {
            System.out.println("Distancia minima: " + dist[origem][destino] + " km");
        }

        System.out.println("Caminho: "
                + FloydWarshall.reconstruirCaminho(origem, destino, proximos, cidades));
    }
}
