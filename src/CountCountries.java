import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CountCountries {
    public static void main(String[] args) throws IOException {
        System.out.println(ContCountries().getOrDefault("España" , 0));
    }
    public static Map<String, Integer> ContCountries() throws IOException{
        BufferedReader reader = new BufferedReader(new FileReader("resources/Colfuturo-Seleccionados.csv"));
        String line;
        String pais;
        Map<String, Integer> alumnosPorPais = new HashMap<>();
        line = reader.readLine();
        while ((line = reader.readLine())!=null){
            pais = line.split(",")[6];
            // trabajar con line
            alumnosPorPais.put(pais, alumnosPorPais.getOrDefault(pais, 0) + 1);
        }
        reader.close();
        return alumnosPorPais;
    }
}