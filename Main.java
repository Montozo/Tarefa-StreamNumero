
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(somas(numeros));
    }
    
    
    public static Integer somas(List<Integer> listaNumero){
        int resultado = listaNumero.stream().filter(c -> {return c % 2 == 0;}).reduce((a , b) -> a + b).get();
        return resultado;
    }
}
