package edu.upc.eetac.dsa.db.orm;

import edu.upc.eetac.dsa.db.orm.Session;
import edu.upc.eetac.dsa.db.orm.util.*;

import java.sql.*;
import java.util.HashMap;
import java.util.List;


public class SessionImpl implements Session {
    private final Connection conn;

    public SessionImpl(Connection conn) {
        this.conn = conn;
    }

    public void save(Object entity) {


        // INSERT INTO Partida () ()
        String insertQuery = QueryHelper.createQueryINSERT(entity);
        // INSERT INTO User (ID, lastName, firstName, address, city) VALUES (0, ?, ?, ?,?)


        PreparedStatement pstm = null;

        try {
            pstm = conn.prepareStatement(insertQuery);
            int i = 1;

            for (String field: ObjectHelper.getFields(entity)) {
                pstm.setObject(i++, ObjectHelper.getter(entity, field));
            }

            pstm.executeQuery();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void close() {

    }

    @Override
//    public Object get(Class theClass, int ID) {
//        return null;
//    }

    public Object get(Class theClass, Object ID) {

        String sql = "SELECT * FROM " + theClass.getSimpleName() + " WHERE nombre = ?";

        try {
            PreparedStatement pstm = conn.prepareStatement(sql);            // 2. Metemos el ID (que en tu caso es el texto "IndianaJones") en el interrogante
            pstm.setObject(1, ID);

            // 3. Ejecutamos la consulta en MariaDB
            ResultSet rs  = pstm.executeQuery();

            // 4. Si la base de datos nos devuelve al usuario...
            if (rs.next()) {
                // Creamos un objeto Usuario vacío usando Java Reflection
                Object o = theClass.getDeclaredConstructor().newInstance();

                // Analizamos cuántas columnas nos ha devuelto MariaDB
                ResultSetMetaData rsmd = rs.getMetaData();
                int numColumns = rsmd.getColumnCount();

                // Bucle para ir columna por columna (nombre, password, correo)
                for (int i = 1; i <= numColumns; i++) {
                    String columnName = rsmd.getColumnName(i); // ej: "nombre"
                    Object value = rs.getObject(i);            // ej: "IndianaJones"

                    // Usamos el ObjectHelper del profe para inyectar el valor en el objeto
                    ObjectHelper.setter(o, columnName, value);
                }

                // Devolvemos el objeto lleno con los datos de la base de datos
                return o;
            }

        } catch (Exception e) {
            System.err.println("Error interno al intentar leer de la base de datos:");
            e.printStackTrace();
        }

        // Si falla o no encuentra al usuario, devuelve null
        return null;
    }

    public void update(Object object) {

    }

    public void delete(Object object) {

    }

    public List<Object> findAll(Class theClass) {
        return null;
    }

    public List<Object> findAll(Class theClass, HashMap params) {
     /*   String theQuery = QueryHelper.createSelectFindAll(theClass, params);
        PreparedStatement pstm = null;
        pstm = conn.prepareStatement(theQuery);

        int i=1;
        for (Object value : params.values()) {
            pstm.setObject(i++, value );
        }
        //ResultSet rs = pstm.executeQuery();




        return result;
*/
     return null;
    }

    public List<Object> query(String query, Class theClass, HashMap params) {
        return null;
    }
}
