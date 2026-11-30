// AI-generated practice example for the CS-426L lab.
import java.util.Arrays;
import mpi.MPI;

public class ScatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        if (MPI.COMM_WORLD.Size() != 4) {
            if (rank == 0) System.out.println("Use four ranks.");
        } else {
            doubleSegments(rank);
        }
        MPI.Finalize();
    }

    private static void doubleSegments(int rank) throws Exception {
        final int root = 0, unit = 4;
        int[] input = new int[16];
        int[] result = new int[16];
        int[] local = new int[unit];
        if (rank == root) {
            for (int i = 0; i < input.length; i++) input[i] = i + 1;
            System.out.println("Input " + Arrays.toString(input));
        }
        MPI.COMM_WORLD.Scatter(input, 0, unit, MPI.INT,
                local, 0, unit, MPI.INT, root);
        System.out.println("Rank " + rank + " gets " + Arrays.toString(local));
        for (int i = 0; i < unit; i++) local[i] *= 2;
        MPI.COMM_WORLD.Gather(local, 0, unit, MPI.INT,
                result, 0, unit, MPI.INT, root);
        if (rank == root) {
            System.out.println("Result " + Arrays.toString(result));
        }
    }
}
