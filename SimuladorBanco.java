public class SimuladorBanco {
    public static void main(String[] args) {
        ColaBanco cola = new ColaBanco();

        System.out.println("--- LLEGADA DE CLIENTES ---");
        // Parametros: ID, Tipo, Tiempo de Llegada (min), Tiempo de Atencion (min)
        cola.encolar(new Cliente("C-01", "General", 1, 5));
        cola.encolar(new Cliente("C-02", "General", 2, 4));
        cola.encolar(new Cliente("P-01", "Preferencial", 3, 3)); 
        cola.encolar(new Cliente("C-03", "General", 4, 2));
        cola.encolar(new Cliente("P-02", "Preferencial", 5, 5)); 

        
        cola.mostrarCola();

        System.out.println("\n--- INICIO DE ATENCIÓN EN VENTANILLA ---");
        int tiempoSimulado = 0;

        while (!cola.estaVacia()) {
            Cliente atendido = cola.desencolar();
            System.out.println("Atendiendo a: " + atendido.id + " (" + atendido.tipoCliente + ")");
            
           
            tiempoSimulado += atendido.tiempoAtencion;
            System.out.println("   --> Tiempo invertido: " + atendido.tiempoAtencion + " min. (Tiempo acumulado del banco: " + tiempoSimulado + " min)");
        }

        System.out.println("\n¡Todos los clientes han sido atendidos exitosamente!");
    }
}