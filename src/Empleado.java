import java.io.Serializable;
public class Empleado implements Serializable {
    private String nombre;
    private int id;
    private int ssalario;

    public Empleado(String nombre, int id, int ssalario) {
        this.nombre = nombre;
        this.id = id;
        this.ssalario = ssalario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSsalario() {
        return ssalario;
    }

    public void setSsalario(int ssalario) {
        this.ssalario = ssalario;
    }

    @Override
    public String toString() {
        return "\n" + "nombre= " + nombre + ", id=" + id + ", salario=" + ssalario;
    }
}
