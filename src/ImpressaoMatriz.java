package src;

public class ImpressaoMatriz {
    
    public static void imprimirMatriz(int[][] matriz, String[] cidades) {
        System.out.printf("%12s", "");

        for (String cidade : cidades) {
            System.out.printf("%12s", cidade);
        }

        System.out.println();

        for (int i = 0; i < cidades.length; i++) {
            System.out.printf("%12s", cidades[i]);

            for (int j = 0; j < cidades.length; j++) {
                if (matriz[i][j] == FloydWarshall.INF) {
                    System.out.printf("%12s", "INF");
                } else {
                    System.out.printf("%12d", matriz[i][j]);
                }
            }

            System.out.println();
        }
    }
}
