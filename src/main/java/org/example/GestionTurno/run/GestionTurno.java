package org.example.GestionTurno.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 */

public class GestionTurno {

	public static void main(String[] args) throws Exception {
		DBServer.start("GestionTurno-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("GestionTurno"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
