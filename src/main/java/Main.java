import java.util.List;

public class Main {
    public static void main(String[] args) {
        NinoDAO dao = new NinoDAO();

        Nino nuevo = new Nino("Elizabeth Gómez", 5, "Grupo A", "Sara Galicia");
        dao.insertarNino(nuevo);

        List<Nino> ninos = dao.consultarNinos();
        for (Nino n : ninos) {
            System.out.println(n.getId() + " - " + n.getNombre() + " - " + n.getEdad() + " años - " + n.getGrupo());
        }

        Nino actualizar = new Nino(1, "Elizabeth Rios Gómez", 6, "Grupo B", "Sara Galicia");
        dao.actualizarNino(actualizar);
        dao.eliminarNino(1);

    }
}