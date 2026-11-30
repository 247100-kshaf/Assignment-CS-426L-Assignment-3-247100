// AI-generated practice example for the CS-426L lab.
import mpi.MPI;

public class PingPong {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        if (MPI.COMM_WORLD.Size() != 2) {
            if (rank == 0) System.out.println("Use two ranks.");
        } else {
            exchange(rank);
        }
        MPI.Finalize();
    }

    private static void exchange(int rank) throws Exception {
        int[] counter = {0};
        final int limit = 10;
        final int request = 1, reply = 2;
        do {
            if (rank == 0) {
                System.out.println("Rank 0 sends " + counter[0]);
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, request);
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, reply);
                System.out.println("Rank 0 receives " + counter[0]);
            } else {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, request);
                counter[0]++;
                System.out.println("Rank 1 returns " + counter[0]);
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, reply);
            }
        } while (counter[0] < limit);
    }
}
