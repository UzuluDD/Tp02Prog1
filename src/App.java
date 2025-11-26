public class App {
    public static void main(String[] args) {
        System.out.println("    SISTEMA UNIVERSITARIO (Lista Enlazada y Recursividad)    \n");

        Materia mat1 = new Materia();
        mat1.setNombreMateria("Matematicas");
        mat1.setCalificacion(9.0f);

        Materia mat2 = new Materia();
        mat2.setNombreMateria("Base de Datos");
        mat2.setCalificacion(8.5f);

        Materia mat3 = new Materia();
        mat3.setNombreMateria("Programacion");
        mat3.setCalificacion(10.0f);

        Profesor prof1 = new Profesor();
        prof1.setNombre("Mario");
        prof1.setApellido("Bros");
        prof1.setTitulo("Ingeniero");
        prof1.agregarMateria(mat3);

        Profesor prof2 = new Profesor();
        prof2.setNombre("Juliana");
        prof2.setApellido("Alvarez");
        prof2.setTitulo("Licenciada");
        prof2.agregarMateria(mat1);

        Estudiante est1 = new Estudiante();
        est1.setNombre("Juan");
        est1.setApellido("Olguin");
        est1.setCarrera("Sistemas");
        est1.agregarMateria(mat1);
        est1.agregarMateria(mat2);

        Estudiante est2 = new Estudiante();
        est2.setNombre("Fabricio");
        est2.setApellido("Bendoleña");
        est2.setCarrera("Sistemas");
        est2.agregarMateria(mat3);

        System.out.println("--- Creando universidad y agregando miembros desordenados... ---");
        
        Universidad uni = new Universidad();

        uni.agregarMiembro(prof1);
        uni.agregarMiembro(prof2);
        uni.agregarMiembro(est1);
        uni.agregarMiembro(est2);

        uni.mostrarMiembros();

        System.out.println("\n--- Pruebas de Búsqueda Binaria ---");
        
        uni.buscarMiembroBinario("Olguin"); 
        uni.buscarMiembroBinario("Bendoleña");
        uni.buscarMiembroBinario("Messi");
    }
}