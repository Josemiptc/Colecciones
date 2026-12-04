import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Pendientes {
    public static void main(String[] args) {
        int [] numeros = {7, 7, 7, 5, 5, 9, 8, 8, 8};
        System.out.println(parejasDePendientes(numeros));
    }
    public static int parejasDePendientes(int[] numeros){
        Map <Integer , Integer> parejas = new HashMap<>();
        int cont = 0;
        for (int i = 0; i < numeros.length;i++){
            parejas.put(numeros[i], parejas.getOrDefault(numeros[i], 0) + 1 );
        }
        for (Integer cuantos: parejas.values()){
                int cantidad = cuantos / 2;
                cont = cont + cantidad;
        }
        return cont;
    }
}
