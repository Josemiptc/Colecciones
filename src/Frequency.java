import java.util.*;

public class Frequency {
    public static void main(String[] args) {
        List <String> palabras = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String entrada = "";
        do {
            entrada = sc.nextLine();
            palabras.add(entrada);
        }while (entrada !="");
        Map<String , Integer> frecuencias = new HashMap<>();
        for (int i = 0; i < palabras.size()-1; i++){
            frecuencias.put(palabras.get(i), frecuencias.getOrDefault(palabras.get(i) , 0) + 1);
        }
        System.out.println(frecuencias);
    }
}
