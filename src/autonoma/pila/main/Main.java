package autonoma.pila.main;


import autonoma.pila.models.EvaluadorBalance;
import java.util.Scanner;

/**
 *
 * @author camil
 */
public class Main {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);
        System.out.println("-----HOLA CARE BOLA-----");
        System.out.println("Ingresa la expresion para saber si esta o no equilibrada :)");
        String expresion = leer.next();
        
        
        if(EvaluadorBalance.estaBalanceado(expresion)){
            System.out.println("La expresion "+ expresion +" esta BALANCEADA :)");
        }else{
            System.out.println("La expresion "+ expresion +" NO esta BALANCEADA :(");
        }
    }
}
