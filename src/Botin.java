import java.util.*;

public class Botin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int participantes;
        System.out.println("Introduce el número de participantes: ");
        participantes = sc.nextInt();
        int[] billetes =  {10, 20, 50, 200, 500};
        System.out.println(repartir(participantes, billetes));

    }
    public static Map<Integer , ArrayList> repartir(int participantes, int[] billetes){
        Map <Integer , ArrayList> billetesparacadauno = new HashMap<>();
        for (Integer i = 0; i < billetes.length; i++){
            billetesparacadauno.computeIfAbsent(i%participantes, k -> new ArrayList<>()).add(billetes[i]);
        }
        return billetesparacadauno;
    }
}
