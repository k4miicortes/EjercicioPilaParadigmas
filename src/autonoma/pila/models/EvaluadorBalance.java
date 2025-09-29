package autonoma.pila.models;

/**
 *
 * @author kamii
 */
public class EvaluadorBalance {   
    public static  boolean estaBalanceado(String expresion){
        PilaGenerica<Character> pilaGenerica = new PilaGenerica<>();
        for(int i = 0; i<expresion.length(); i++){
            char c = expresion.charAt(i);
            if(c == '('){
                pilaGenerica.push(c);
            }else if(c == ')'){
                if(pilaGenerica.isEmpty()){
                    return false;
                }
                pilaGenerica.pop();
            }
        }
        return pilaGenerica.isEmpty();
    }
}
