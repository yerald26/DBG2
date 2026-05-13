package edu.upc.eetac.dsa.db.orm.dao;

import edu.upc.eetac.dsa.db.orm.FactorySession;
import edu.upc.eetac.dsa.db.orm.Session;
import edu.upc.eetac.dsa.db.orm.model.*;

import java.util.HashMap;
import java.util.List;

public class UsuarioDAOImpl implements IUsuarioDAO {


    public void addUsuario(String nombre, String password, String correo) {
        Session session = null;
        int employeeID = 0;
        try {
            session = FactorySession.openSession();
            Usuario usuario = new Usuario(nombre, password, correo);
            session.save(usuario);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
    }


    public Usuario getUsuario(String nombre) {
        Session session = null;
        Usuario usuario = null;
        try {
            session = FactorySession.openSession();
            usuario = (Usuario)session.get(Usuario.class, nombre);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }

        return usuario;
    }


    public void updateUsuario(String nombre, String newPassword, String newCorreo) {
        Usuario usuario = this.getUsuario(nombre);
        usuario.setNombre(nombre);
        usuario.setPassword(newPassword);
        usuario.setCorreo(newCorreo);

        Session session = null;
        try {
            session = FactorySession.openSession();
            session.update(usuario);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
    }


    public void deleteUsuario(String nombre) {
        Usuario usuario = this.getUsuario(nombre);
        Session session = null;
        try {
            session = FactorySession.openSession();
            session.delete(usuario);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }

    }


    public List<Usuario> getUsuarios() {
        Session session = null;
        List<Usuario> usuarioList =null;
        try {
            session = FactorySession.openSession();
            usuarioList = session.findAll(Usuario.class);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
        return usuarioList;
    }


    public List<Usuario> getEmployeeByDept(int deptID) {

        // SELECT e.name, d.name FROM Employees e, DEpt d WHERE e.deptId = d.ID AND e.edat>87 AND ........

//        Connection c =

        Session session = null;
        List<Usuario> usuarioList =null;
        try {
            session = FactorySession.openSession();


            HashMap<String, Integer> params = new HashMap<String, Integer>();
            params.put("deptID", deptID);

            usuarioList = session.findAll(Usuario.class, params);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
        return usuarioList;
    }

    /*

    public void customQuery(xxxx) {
        Session session = null;
        List<Employee> employeeList=null;
        try {
            session = FactorySession.openSession();
            Connection c = session.getConnection();
            c.createStatement("SELECT * ")

        }
*/

}
