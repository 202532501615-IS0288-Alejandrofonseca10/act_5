public class Cliente {
    
    String id;
    String tipoCliente; 
    int tiempoLlegada;   
    int tiempoAtencion;  

    public Cliente(String id, String tipoCliente, int tiempoLlegada, int tiempoAtencion) {
        this.id = id;
        this.tipoCliente = tipoCliente;
        this.tiempoLlegada = tiempoLlegada;
        this.tiempoAtencion = tiempoAtencion;
    }

    @Override
    public String toString() {
        return "[" + id + " | " + tipoCliente + " | Llegó min: " + tiempoLlegada + "]";
    }
}
