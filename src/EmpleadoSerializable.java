import java.util.ArrayList;
public class EmpleadoSerializable {
    public static void main(String[] args) {
            ArrayList<Empleado> lista = new ArrayList<Empleado>();
            añadirLista add = new añadirLista();
            add.addEmpleado(lista);

            guardarArchivo guardar = new guardarArchivo();
            guardar.guardarBinario(lista);
            System.out.println("Lista de libros guardados");

            System.out.println("Leyendo lista de libros...");

            leerArchivo leer = new leerArchivo();
            leer.leerBinario();
    }
}