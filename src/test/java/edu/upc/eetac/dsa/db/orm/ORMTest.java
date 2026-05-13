package edu.upc.eetac.dsa.db.orm;
import edu.upc.eetac.dsa.db.orm.model.Usuario;
import org.junit.Test;

public class ORMTest {


    @Test
    public void registerTest() {
        String url = "127.0.0.1";
        String user = "root";
        String password = "1234";


        Session session = FactorySession.openSession(); //url, user, password);
        Usuario nuevoJugador = new Usuario (" ", "589", "izan@gmail.com");
        session.save(nuevoJugador);

        ///
        // POST ==> hi ha un nou usuari a la taula POU
        //
    }

    @Test
    public void loginTest() {
        String url = "127.0.0.1";
        String user = "root";
        String password = "1234";

        Session session = FactorySession.openSession();

        Usuario jugadorRecuperado = (Usuario) session.get(Usuario.class, "izan");

        System.out.println("Usuario recuperado:" +jugadorRecuperado.getNombre());
    }
}
