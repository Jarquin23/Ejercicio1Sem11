package org.example.GestionTurno.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import java.util.*;

@Entity
public class ServicioTurnos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 2000)
    private String resultado;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    @Action("ejecutar()")
    public void ejecutar()
    {
        Queue<String> cola = new LinkedList<>();

        cola.offer("Cliente 1: Ana");
        cola.offer("Cliente 2: Roman");
        cola.offer("Cliente 3: Bryan");
        cola.offer("Cliente 4: Juanito");
        cola.offer("Cliente 5: Maria");
        cola.offer("Cliente 6: Antonio");
        cola.offer("Cliente 7: Rocío");
        cola.offer("Cliente 8: Ariadna");

        StringBuilder texto =  new StringBuilder();

        texto.append("GESTIÓN DE TURNOS\n");
        texto.append("==================\n\n");

        int turno = 1;

        while (!cola.isEmpty()) {
            texto.append("Turno #").append(turno).append("\n");
            String siguiente= cola.peek();
            texto.append("Cliente en espera: ").append(siguiente).append("\n");

            String atendidos = cola.poll();
            texto.append("Cliente atendido: ").append(atendidos).append("\n");

            texto.append("Pendientes de atender: ").append(cola.size()).append("\n");
            texto.append("------------------------\n");
            turno++;
        }
        texto.append("\n=== FIN DE JORNADA ===");
        texto.append("\nTotal de clientes atendidos: ").append(turno - 1);

        this.resultado = texto.toString();
    }
}
