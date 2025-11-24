package cliente;

import servidor.Servidor;

import java.rmi.Naming;

public class Cliente {

    public static String consultar(int id) throws Exception{
        String resultado = null;
        String rmiObjectName = "rmi//localhost/Datos";
        Servidor servicio =(Servidor) Naming.lookup(rmiObjectName);


        return resultado;
    }

    public static void main(String[] args) {

    }
}
