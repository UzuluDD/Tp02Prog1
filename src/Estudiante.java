public class Estudiante {

    private Integer edad;
    private String nombre;
    private String apellido;
    private String carrera;
    

    private Float promedio;
    private ListaEnlazada materias; 


    public Estudiante() {

        this.materias = new ListaEnlazada();
    }


    public Integer getEdad(){ return this.edad; }
    public void setEdad(Integer edad){
        if (edad < 16){
            System.out.println("edad no valida");
            this.edad = -1; 
        } else {
            this.edad = edad;
        }
    }

    public String getNombre(){ return this.nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }

    public String getApellido(){ return this.apellido; }
    public void setApellido(String apellido){ this.apellido = apellido; }

    public String getCarrera(){ return this.carrera; }
    public void setCarrera(String carrera){ this.carrera = carrera; }



    public ListaEnlazada getMaterias(){
        return this.materias;
    }


    public void agregarMateria(Materia materia){
        this.materias.agregar(materia);

        this.promedio = calcularPromedio();
    }

    public Float getPromedio(){
        return this.promedio;
    }


    public Float calcularPromedio() {
        if (materias.esVacia()) return 0.0f;
        return calcularPromedioRecursivo(materias.getCabeza(), 0.0f, 0);
    }


    private Float calcularPromedioRecursivo(Nodo nodoActual, float suma, int cantidad) {

        if (nodoActual == null) {
            if (cantidad == 0) return 0.0f;
            return suma / cantidad;
        }


        Object dato = nodoActual.getDato();

        Materia materia = (Materia) dato;

        float nuevaSuma = suma + materia.getCalificacion();
 
        return calcularPromedioRecursivo(nodoActual.getSiguiente(), nuevaSuma, cantidad + 1);
    }
}