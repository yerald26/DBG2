package edu.upc.eetac.dsa.db.orm;
import edu.upc.eetac.dsa.db.orm.model.Usuario;
import edu.upc.eetac.dsa.db.orm.util.ObjectHelper;
import org.junit.Assert;
import org.junit.Test;

import java.lang.reflect.InvocationTargetException;

public class ObjectHelperTest {


    @Test
    public void setterTest() throws NoSuchFieldException, InvocationTargetException, IllegalAccessException {
        Usuario e = new Usuario("nombreViejo","contraVieja", "correo@viejo.com");

        ObjectHelper.setter(e, "nombre", "Pepito");
        ObjectHelper.setter(e, "password", "321");

        Assert.assertEquals("Pepito", e.getNombre());
        Assert.assertEquals("321", e.getPassword());

    }


    @Test
    public void getterTest() throws NoSuchFieldException, InvocationTargetException, IllegalAccessException {
        Usuario e = new Usuario("Pepito","Grillo", "pepito@grillo.com" );


        String userName = (String) ObjectHelper.getter(e, "nombre");
        String userSurname = (String) ObjectHelper.getter(e, "password");


        Assert.assertEquals("Pepito", userName);
        Assert.assertEquals("Grillo", userSurname);

    }

}
