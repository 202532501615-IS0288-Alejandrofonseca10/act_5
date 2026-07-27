public class ColaBanco {
    private Nodo frente;
    private Nodo finalCola;

    public ColaBanco() {
        this.frente = null;
        this.finalCola = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public void encolar(Cliente cliente) {
        Nodo nuevo = new Nodo(cliente);

        // Caso 1: Si la cola está vacía
        if (estaVacia()) {
            frente = nuevo;
            finalCola = nuevo;
            return;
        }

       
        if (cliente.tipoCliente.equalsIgnoreCase("Preferencial")) {
            if (frente.cliente.tipoCliente.equalsIgnoreCase("General")) {
                nuevo.siguiente = frente;
                frente = nuevo;
            } else {
                Nodo actual = frente;
                while (actual.siguiente != null && actual.siguiente.cliente.tipoCliente.equalsIgnoreCase("Preferencial")) {
                    actual = actual.siguiente;
                }
                nuevo.siguiente = actual.siguiente;
                actual.siguiente = nuevo;
                
                if (nuevo.siguiente == null) {
                    finalCola = nuevo;
                }
            }
        } 
        
        else {
            finalCola.siguiente = nuevo;
            finalCola = nuevo;
        }
    }

    
    public Cliente desencolar() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return null;
        }

        Cliente clienteAtendido = frente.cliente;
        frente = frente.siguiente; 

        
        if (frente == null) {
            finalCola = null;
        }

        return clienteAtendido;
    }

   
    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("Cola vacía.");
            return;
        }
        Nodo actual = frente;
        System.out.print("Fila actual -> ");
        while (actual != null) {
            System.out.print(actual.cliente + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("FIN");
    }
}