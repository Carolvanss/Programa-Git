public class Nino {
    private int id;
    private String nombre;
    private int edad;
    private String grupo;
    private String acudiente;

    public Nino(String nombre, int edad, String grupo, String acudiente) {
        this.nombre = nombre;
        this.edad = edad;
        this.grupo = grupo;
        this.acudiente = acudiente;
    }

    public Nino(int id, String nombre, int edad, String grupo, String acudiente) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.grupo = grupo;
        this.acudiente = acudiente;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }
    public String getAcudiente() { return acudiente; }
    public void setAcudiente(String acudiente) { this.acudiente = acudiente; }
}