import java.util.HashMap;
import java.util.Map;

public class Sorteo {
    public static void main(String[] args) {
        String[] boletos = {"00004", "03847", "39804"};
        System.out.println(terminaciones(boletos));
    }
    public static Map<Character , Integer> terminaciones(String[] boletos){
        Map<Character, Integer> terminaciones = new HashMap<>();
        for (int i = 0; i < boletos.length;i++){
            Character ultimo = boletos[i].charAt(4);
            terminaciones.put(ultimo , terminaciones.getOrDefault(ultimo, 0) + 1);
        }
        return terminaciones;
    }
}
