package autonoma.pila.models;

/**
 *
 * @author kAmii
 */
public class NodeGenerico <T>{
    private T value;
    private NodeGenerico<T> below;
    
    public NodeGenerico(T value){
        this.value = value;
        this.below = null;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public NodeGenerico<T> getBelow() {
        return below;
    }

    public void setBelow(NodeGenerico<T> below) {
        this.below = below;
    }

    

    
    
    
    
}
