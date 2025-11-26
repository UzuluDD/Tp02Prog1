public class Profesor {

    private String nombre;
    private String apellido;
    private String titulo; 
    

    private ListaEnlazada materiasAsignadas;

    public Profesor() {
        this.materiasAsignadas = new ListaEnlazada();
    }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }



    public ListaEnlazada getMateriasAsignadas() {
        return materiasAsignadas;
    }


    public void agregarMateria(Materia materia) {
        this.materiasAsignadas.agregar(materia);
    }


    public void mostrarMaterias() {
        System.out.println("Materias dictadas por " + nombre + " " + apellido + ":");
        
        if (materiasAsignadas.esVacia()) {
            System.out.println(" - No tiene materias asignadas.");
            return;
        }

        Nodo actual = materiasAsignadas.getCabeza();
        while (actual != null) {

            Materia mat = (Materia) actual.getDato(); 
            
            System.out.println(" - " + mat.getNombreMateria());
            
            actual = actual.getSiguiente();
        }
    }
}
