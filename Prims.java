public class Prims {
    public static void main(String[] args) {

        int graph[][] = {
                {0, 2, 3, 0},
                {2, 0, 1, 4},
                {3, 1, 0, 5},
                {0, 4, 5, 0}
        };

        boolean visited[] = new boolean[4];
        visited[0] = true;

        int edges = 0, cost = 0;

        System.out.println("Edges:");

        while (edges < 3) {

            int min = 999, x = 0, y = 0;

            for (int i = 0; i < 4; i++) {

                if (visited[i]) {

                    for (int j = 0; j < 4; j++) {

                        if (!visited[j] && graph[i][j] != 0) {

                            if (graph[i][j] < min) {
                                min = graph[i][j];
                                x = i;
                                y = j;
                            }
                        }
                    }
                }
            }

            System.out.println(x + " - " + y + " = " + min);

            visited[y] = true;
            cost += min;
            edges++;
        }

        System.out.println("Total Cost = " + cost);
    }
}